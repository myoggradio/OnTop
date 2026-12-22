package myoggradio.ontop;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
public class Postgres
{
	private String benutzer = null;
	private String passwort = null;;
	private String url = null;
	private String driver = null;
    private Connection con = null;
    private PreparedStatement stmt = null;
    public Postgres()
    {
   		benutzer = Parameter.pbenutzer;
		passwort = Parameter.ppasswort;
		url = Parameter.purl;
		driver = Parameter.pdriver;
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
                Protokol.write("Postgres:connect:Exception:");
                Protokol.write(e.toString());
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
    		Protokol.write("Postgres:close:Exception:");
    		Protokol.write(e.toString());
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
    		Protokol.write("Postgres:commit:Exception:");
    		Protokol.write(e.toString());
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
            Protokol.write("Postgres:insertTomcatRaw:Exception:");
            Protokol.write(e.toString());
        }
    }
    public void insert(Timestamp zeit,double cpu,double mem,String benutzer,String befehl)
    {
    	if (con == null) connect();
    	String sql = "insert into sammeln (";
    	sql += " zeit";
    	sql += ",cpu";
    	sql += ",mem";
    	sql += ",benutzer";
    	sql += ",befehl";
    	sql += ")";
    	sql += " values (?,?,?,?,?)";
        try 
        {
        	stmt = con.prepareStatement(sql);
            stmt.setTimestamp(1,zeit);
            stmt.setDouble(2,cpu);
            stmt.setDouble(3,mem);
            stmt.setString(4,benutzer);
            stmt.setString(5,befehl);
            stmt.executeUpdate();
            stmt.close();
        } 
        catch (Exception e) 
        {
            Protokol.write("Postgres:insert:Exception:");
            Protokol.write(e.toString());
        }
    }
    public void insertCPU(Timestamp zeit,double cpu)
    {
    	if (con == null) connect();
    	String sql = "insert into cpuraw (";
    	sql += " zeit";
    	sql += ",cpu";
    	sql += ")";
    	sql += " values (?,?)";
        try 
        {
        	stmt = con.prepareStatement(sql);
            stmt.setTimestamp(1,zeit);
            stmt.setDouble(2,cpu);
            stmt.executeUpdate();
            stmt.close();
        } 
        catch (Exception e) 
        {
            Protokol.write("Postgres:insertCPU:Exception:");
            Protokol.write(e.toString());
        }
    }
    public void insert_select()
    {
    	if (con == null) connect();
    	String sql = "insert into tageswerte select current_date - 1,count(*),sum(cpu),benutzer,befehl from sammeln where date(timezone('Europe/Berlin',zeit)) = current_date - 1 group by benutzer,befehl";
        try 
        {
        	Protokol.write(sql);
            stmt = con.prepareStatement(sql);
            stmt.executeUpdate();
            stmt.close();
        } 
        catch (Exception e) 
        {
            Protokol.write("Postgres:insert_select:Exception:");
            Protokol.write(e.toString());
        }
    }
    public void delete()
    {
    	if (con == null) connect();
    	String sql = "delete from tageswerte where zeit = current_date - 1";
        try 
        {
        	Protokol.write(sql);
            stmt = con.prepareStatement(sql);
            stmt.executeUpdate();
            stmt.close();
        } 
        catch (Exception e) 
        {
            Protokol.write("Postgres:delete:Exception:");
            Protokol.write(e.toString());
        }
    }
}