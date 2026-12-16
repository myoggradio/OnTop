package eu.myoggradio.ontop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.sql.PooledConnection;

import org.postgresql.ds.PGConnectionPoolDataSource;

import jakarta.servlet.ServletContext;
public class Postgres
{
	private ServletContext context = null;
	private String benutzer = null;
	private String passwort = null;;
    private Connection con = null;
    private PreparedStatement stmt = null;
    private PGConnectionPoolDataSource cpds = null;
    private PooledConnection pcon = null;
    public Postgres(ServletContext context,String pbenutzer,String ppasswort,String purl,String pdriver)
    {
    	this.context = context;
   		benutzer = pbenutzer;
		passwort = ppasswort;
		cpds = new PGConnectionPoolDataSource();
		cpds.setServerNames(new String[] {"localhost"});
		cpds.setPortNumbers(new int[] {5432});
		cpds.setDatabaseName("ontop");
		cpds.setUser(benutzer);
		cpds.setPassword(passwort);
		try 
		{
			pcon = cpds.getPooledConnection();
		} 
		catch (SQLException e) 
		{
			pcon = null;
			context.log("Postgres::Exception:");
			context.log(e.toString());
		}
     }
    public void connect() 
    {
        if (pcon == null)
        {
            try
            {
            	pcon = cpds.getPooledConnection();
            } 
            catch (Exception e) 
            {
                pcon = null;
                context.log("Postgres:connect:Exception:");
                context.log(e.toString());
            }
        }
        try
        {
        	con = pcon.getConnection();
        }
        catch (Exception e)
        {
            con = null;
            context.log("Postgres:connect:Exception:");
            context.log(e.toString());
        }
        return;
    }
    public void close()
    {
    	try
    	{
    		con.close();
    		con = null;
    	}
    	catch (Exception e)
    	{
    		context.log("Postgres:close:Exception:");
    		context.log(e.toString());
    	}
    }
    public void commit()
    {
    	try
    	{
    		con.commit();
    	}
    	catch (Exception e)
    	{
    		context.log("Postgres:commit:Exception:");
    		context.log(e.toString());
    	}
    }
    public void insertTomcatRaw(String datum,int dauer,String pfad)
    {
    	if (con == null) connect();
    	String sql = "insert into tomcatraw (";
    	sql += " datum";
    	sql += ",dauer";
    	sql += ",pfad";
    	sql += ")";
    	sql += " values (?,?,?)";
        try 
        {
        	stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setInt(2,dauer);
            stmt.setString(3,pfad);
            stmt.executeUpdate();
            stmt.close();
        } 
        catch (Exception e) 
        {
        	con = null;
            context.log("Postgres:insertTomcatRaw:Exception:");
            context.log(e.toString());
        }
        finally
        {
        	try 
        	{
				pcon.close();
			} 
        	catch (SQLException e) 
        	{
                context.log("Postgres:insertTomcatRaw:close:Exception:");
                context.log(e.toString());
			}
        }
    }
}