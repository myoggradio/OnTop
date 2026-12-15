package eu.myoggradio.ontop;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletContext;
public class Postgres
{
	private ServletContext context = null;
	private String benutzer = null;
	private String passwort = null;;
	private String url = null;
	private String driver = null;
    private Connection con = null;
    private PreparedStatement stmt = null;
    public Postgres(ServletContext context,String pbenutzer,String ppasswort,String purl,String pdriver)
    {
   		benutzer = pbenutzer;
		passwort = ppasswort;
		url = purl;
		driver = pdriver;
     }
    public void connect() 
    {
        if (con == null)
        {
            try
            {
                Class.forName(driver);
                con = DriverManager.getConnection(url, benutzer, passwort);
                con.setAutoCommit(true);
            } 
            catch (Exception e) 
            {
                con = null;
                context.log("Postgres:connect:Exception:");
                context.log(e.toString());
            }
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
    }
}