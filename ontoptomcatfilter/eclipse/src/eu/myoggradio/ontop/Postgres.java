package eu.myoggradio.ontop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import jakarta.servlet.ServletContext;
public class Postgres
{
	private ServletContext context = null;
    private static DataSource ds = null;
    public Postgres(ServletContext context)
    {
    	this.context = context;
    }
    public void init()
    {
    	context.log("Postgres:init:gestarted");
    	try
    	{
    		if (ds == null)
    		{
    			Context initContext = new InitialContext();
    			Context envContext = (Context) initContext.lookup("java:comp/env");
    			ds = (DataSource) envContext.lookup("jdbc/ontop");
    	    	context.log("Postgres:init:DataSource erzeugt");
    		}
    	}
    	catch (Exception e)
    	{
    		context.log("Postgres:init:Exception:");
    		context.log(e.toString());
    	}
    }
    public void insertTomcatRaw(String datum,int dauer,String pfad,String ip,int status, int cpu)
    {
    	String sql = "insert into tomcatraw (";
    	sql += " datum";
    	sql += ",dauer";
    	sql += ",pfad";
    	sql += ",ip";
    	sql += ",status";
    	sql += ",cpu";
    	sql += ")";
    	sql += " values (?,?,?,?,?,?)";
        try (Connection con = ds.getConnection()) 
        {
            PreparedStatement stmt = null;
        	stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setInt(2,dauer);
            stmt.setString(3,pfad);
            stmt.setString(4,ip);
            stmt.setInt(5,status);
            stmt.setInt(6,cpu);
            stmt.executeUpdate();
            stmt.close();
        } 
        catch (Exception e) 
        {
            context.log("Postgres:insertTomcatRaw:Exception:");
            context.log(e.toString());
        }
     }
}