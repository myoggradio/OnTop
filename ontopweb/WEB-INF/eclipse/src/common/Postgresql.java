package common;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import jakarta.servlet.ServletContext;
public class Postgresql
{
	private Protokol protokol = null;
	private String benutzer;
	private String passwort;
	private String url;
	private String driver;
    private Connection con = null;
    private PreparedStatement stmt = null;
    public Postgresql(ServletContext context)
    {
    	protokol = new Protokol(context);
   		benutzer = context.getInitParameter("pbenutzer");
		passwort = context.getInitParameter("ppasswort");
		url = context.getInitParameter("purl");
		driver = context.getInitParameter("pdriver");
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
                protokol.write("Postgresql:connect:Exception:");
                protokol.write(e.toString());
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
    		protokol.write("Postgresql:close:Exception:");
    		protokol.write(e.toString());
    	}
    }
    public String statistiken()
    {
    	String erg = "";
    	if (con == null) connect();
    	long anz1 = 0;
    	long anz2 = 0;
    	long anz3 = 0;
    	long anz4 = 0;
    	String sql1 = "select count(*) from sammeln";
    	String sql2 = "select count(*) from tageswerte";
    	String sql3 = "select count(*) from cpuraw";
    	String sql4 = "select count(*) from tomcatraw";
        try 
        {
            PreparedStatement stmt1 = con.prepareStatement(sql1);
            ResultSet rs1 = stmt1.executeQuery();
            while (rs1.next())
            {
            	anz1 = rs1.getLong(1);
            }
            rs1.close();
            stmt1.close();
            erg += "Anzahl S&auml;tze sammeln: " + anz1 + "<br/>";
            //
            PreparedStatement stmt2 = con.prepareStatement(sql2);
            ResultSet rs2 = stmt2.executeQuery();
            while (rs2.next())
            {
            	anz2 = rs2.getLong(1);
            }
            rs2.close();
            stmt2.close();
            erg += "Anzahl S&auml;tze tageswerte: " + anz2 + "<br/>";
            //
            PreparedStatement stmt3 = con.prepareStatement(sql3);
            ResultSet rs3 = stmt3.executeQuery();
            while (rs3.next())
            {
            	anz3 = rs3.getLong(1);
            }
            rs3.close();
            stmt3.close();
            erg += "Anzahl S&auml;tze cpuraw: " + anz3 + "<br/>";
            //
            PreparedStatement stmt4 = con.prepareStatement(sql4);
            ResultSet rs4 = stmt4.executeQuery();
            while (rs4.next())
            {
            	anz4 = rs4.getLong(1);
            }
            rs4.close();
            stmt4.close();
            erg += "Anzahl S&auml;tze tomcatraw: " + anz4 + "<br/>";
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:statistiken:Exception:");
            protokol.write(e.toString());
            erg = e.toString();
        }
        return erg;
    }
    public String vacuum()
    {
    	String erg = "";
    	if (con == null) connect();
    	String sql1 = "vacuum sammeln";
    	String sql2 = "vacuum tageswerte";
    	String sql3 = "vacuum cpuraw";
    	String sql4 = "vacuum tomcatraw";
        try 
        {
        	stmt = con.prepareStatement(sql1);
            stmt.executeUpdate();
          	stmt = con.prepareStatement(sql2);
            stmt.executeUpdate();
          	stmt = con.prepareStatement(sql3);
            stmt.executeUpdate();
          	stmt = con.prepareStatement(sql4);
            stmt.executeUpdate();
            stmt.close();
            erg = "vacuum fuer alle Tabellen durchgefuehrt";
        } 
        catch (Exception e) 
        {
            protokol.write("Postgres:vacuum:Exception:");
            protokol.write(e.toString());
            erg = e.toString();
        }
        return erg;
    }
    public String reindex()
    {
    	String erg = "";
    	if (con == null) connect();
    	String sql1 = "reindex table sammeln";
    	String sql2 = "reindex table tageswerte";
    	String sql3 = "reindex table cpuraw";
    	String sql4 = "reindex table tomcatraw";
        try 
        {
        	stmt = con.prepareStatement(sql1);
            stmt.executeUpdate();
          	stmt = con.prepareStatement(sql2);
            stmt.executeUpdate();
          	stmt = con.prepareStatement(sql3);
            stmt.executeUpdate();
          	stmt = con.prepareStatement(sql4);
            stmt.executeUpdate();
            stmt.close();
            erg = "reindex fuer alle Tabellen durchgefuehrt";
        } 
        catch (Exception e) 
        {
            protokol.write("Postgres:reindex:Exception:");
            protokol.write(e.toString());
            erg = e.toString();
        }
        return erg;
    }
    public String TageswerteAktualisieren()
    {
    	String erg = "";
      	erg += delete_Tageswerte() + "<br/>";
    	erg += insert_Tageswerte() + "<br/>";
    	return erg;
    }
    public String insert_Tageswerte()
    {
    	String erg = "";
    	if (con == null) connect();
    	String sql = "insert into tageswerte select current_date - 1,count(*),sum(cpu),benutzer,befehl from sammeln where date(zeit) = current_date - 1 group by benutzer,befehl";
        try 
        {
        	stmt = con.prepareStatement(sql);
            int anzahl = stmt.executeUpdate();
            stmt.close();
            erg = "Anzahl S&auml;tze inserted: " + anzahl;
        } 
        catch (Exception e) 
        {
            protokol.write("Postgres:insert_select:Exception:");
            protokol.write(e.toString());
            erg = e.toString();
        }
        return erg;
    }
    public String delete_Tageswerte()
    {
    	String erg = "";
    	if (con == null) connect();
    	String sql = "delete from tageswerte where zeit = current_date - 1";
        try 
        {
        	stmt = con.prepareStatement(sql);
            int anzahl = stmt.executeUpdate();
            stmt.close();
            erg = "Anzahl S&auml;tze deleted: " + anzahl;
        } 
        catch (Exception e) 
        {
            protokol.write("Postgres:delete:Exception:");
            protokol.write(e.toString());
            erg = e.toString();
        }
        return erg;
    }
    public String deleteOldData() 
    {
    	if (con == null) connect();
    	DateFormat df1 = new SimpleDateFormat("yyyy");
       	DateFormat df2 = new SimpleDateFormat("-MM-dd--HH-mm-ss");
    	Date jetzt = new Date();
    	String syyyy = df1.format(jetzt);
    	int yyyy = Integer.parseInt(syyyy)-1;
    	String sjetzt = yyyy + df2.format(jetzt);
    	String msg = "Anzahl geloeschter Saetze: ";
        String sql1 = "delete from sammeln where date(timezone('Europe/Berlin',zeit)) < current_date - 366";
        String sql2 = "delete from tageswerte where zeit < current_date - 366";
        String sql3 = "delete from tomcatraw where datum < ?";
        String sql4 = "delete from cpuraw where date(timezone('Europe/Berlin',zeit)) < current_date - 366";
        try 
        {
            stmt = con.prepareStatement(sql1);
            int anzahl1 = stmt.executeUpdate();
            msg = msg + anzahl1;
            stmt = con.prepareStatement(sql2);
            int anzahl2 = stmt.executeUpdate();
            msg = msg + " + " + anzahl2;
            stmt = con.prepareStatement(sql3);
            stmt.setString(1,sjetzt);
            int anzahl3 = stmt.executeUpdate();
            msg = msg + " + " + anzahl3;
            stmt = con.prepareStatement(sql4);
            int anzahl4 = stmt.executeUpdate();
            msg = msg + " + " + anzahl4;
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:deleteOldData:Exception:");
            protokol.write(e.toString());
            msg = "Postgresql:deleteOldData:Exception:" + e.toString();
        }
        return msg;
    }
    public ArrayList<SatzCpuraw> selectCpuHeute(int tageminus) 
    {
    	if (con == null) connect();
    	ArrayList<SatzCpuraw> erg = new ArrayList<SatzCpuraw>();
        ResultSet rs = null;
        String sql = "Select zeit,cpu";
        sql += " from cpuraw";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tageminus;
        sql += " order by zeit asc";
        try 
        {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzCpuraw satz = new SatzCpuraw();
            	satz.setZeit(rs.getTimestamp(1));
            	satz.setCpu(rs.getDouble(2));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectCpuHeute:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectSammelnBenutzerStundenweise(String benutzer,int tage) 
    {
     	benutzer = benutzer.strip();
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select sum(cpu)/count(*),count(*),benutzer,extract(hour from zeit)";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " and (benutzer = ? or benutzer = ?)";
        sql += " group by benutzer,extract(hour from zeit)";
        sql += " order by benutzer,extract(hour from zeit) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
			stmt.setString(1,benutzer);
			stmt.setString(2,benutzer + "+");
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setCpu(rs.getDouble(1));
            	satz.setAnzahl(rs.getInt(2));
            	satz.setBenutzer(rs.getString(3));
            	satz.setBefehl(rs.getString(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectSammelnBenutzerStundenweise:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectSammelnStundeMinuteBenutzer(int tage,int stunde,int minute) 
    {
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select zeit,cpu,mem,benutzer,befehl";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " and extract(hour from zeit) = ?";
        sql += " and extract(minute from zeit) = ?";
        sql += " order by zeit desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1,stunde);
            stmt.setInt(2,minute);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setZeit(rs.getTimestamp(1));
            	satz.setCpu(rs.getDouble(2));
            	satz.setMem(rs.getDouble(3));
            	satz.setAnzahl(1);
            	satz.setBenutzer(rs.getString(4));
            	satz.setBefehl(rs.getString(5));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectSammelnStundeMinuteBenutzer:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectSammelnStundeMinute(int tage,int stunde) 
    {
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select sum(cpu)/count(*),max(mem),count(*),extract(minute from zeit)";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " and extract(hour from zeit) = ?";
        sql += " group by extract(minute from zeit)";
        sql += " order by extract(minute from zeit) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1,stunde);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setCpu(rs.getDouble(1));
            	satz.setMem(rs.getDouble(2));
            	satz.setAnzahl(rs.getInt(3));
            	satz.setBefehl(stunde + ":" + Util.format(rs.getInt(4),2));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectSammelnStundeMinute:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectSammelnStundenweise(int tage) 
    {
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select sum(cpu)/count(*),max(mem),count(*),extract(hour from zeit)";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " group by extract(hour from zeit)";
        sql += " order by extract(hour from zeit) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setCpu(rs.getDouble(1));
            	satz.setMem(rs.getDouble(2));
            	satz.setAnzahl(rs.getInt(3));
            	satz.setBefehl(rs.getString(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectSammelnStundenweise:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectSammelnBenutzer(String benutzer,int tage,int stunde) 
    {
    	protokol.write("Postgresql:selectSammelnBenutzer:" + ">" + benutzer + "<>" + tage + "<");
    	benutzer = benutzer.strip();
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select zeit,cpu,mem,benutzer,befehl";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " and (benutzer = ? or benutzer = ?)";
        sql += " and extract(hour from zeit) = ?";
        sql += " order by zeit desc";
        try 
        {
            stmt = con.prepareStatement(sql);
			stmt.setString(1,benutzer);
			stmt.setString(2,benutzer + "+");
			stmt.setInt(3,stunde);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setZeit(rs.getTimestamp(1));
            	satz.setCpu(rs.getDouble(2));
            	satz.setMem(rs.getDouble(3));
            	satz.setBenutzer(rs.getString(4));
            	satz.setBefehl(rs.getString(5));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectSammelnBenutzer:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectSammelnSummiert(int tage) 
    {
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select sum(cpu)/count(*),sum(mem)/count(*),count(*),benutzer,befehl";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " group by benutzer,befehl";
        sql += " order by sum(cpu) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setCpu(rs.getDouble(1));
            	satz.setMem(rs.getDouble(2));
            	satz.setAnzahl(rs.getInt(3));
            	satz.setBenutzer(rs.getString(4));
            	satz.setBefehl(rs.getString(5));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectSammelnSummiert:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectSammelnSummiertKurve(int tage) 
    {
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select sum(cpu)/count(*),sum(mem)/count(*),count(*),benutzer";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " group by benutzer";
        sql += " order by sum(cpu) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setCpu(rs.getDouble(1));
            	satz.setMem(rs.getDouble(2));
            	satz.setAnzahl(rs.getInt(3));
            	satz.setBenutzer(rs.getString(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectSammelnSummiertKurve:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectMemoryTop10(int tage) 
    {
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select zeit,cpu,mem,benutzer,befehl";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " order by mem desc";
        sql += " limit 10";
        try 
        {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setZeit(rs.getTimestamp(1));
            	satz.setCpu(rs.getDouble(2));
            	satz.setMem(rs.getDouble(3));
            	satz.setBenutzer(rs.getString(4));
            	satz.setBefehl(rs.getString(5));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectMemoryTop10:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzSammeln> selectCpuTop10(int tage) 
    {
    	if (con == null) connect();
    	ArrayList<SatzSammeln> erg = new ArrayList<SatzSammeln>();
        ResultSet rs = null;
        String sql = "Select zeit,cpu,mem,benutzer,befehl";
        sql += " from sammeln";
        sql += " where date(timezone('Europe/Berlin',zeit)) = current_date - " + tage;
        sql += " order by cpu desc";
        sql += " limit 10";
        try 
        {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzSammeln satz = new SatzSammeln();
            	satz.setZeit(rs.getTimestamp(1));
            	satz.setCpu(rs.getDouble(2));
            	satz.setMem(rs.getDouble(3));
            	satz.setBenutzer(rs.getString(4));
            	satz.setBefehl(rs.getString(5));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectMemoryTop10:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTageswerte> selectTageswerte(String benutzer) 
    {
    	benutzer = benutzer.strip();
    	if (con == null) connect();
    	ArrayList<SatzTageswerte> erg = new ArrayList<SatzTageswerte>();
        ResultSet rs = null;
        String sql = "Select zeit,sum(cpu),sum(anzahl)";
        sql += " from tageswerte";
        sql += " where (benutzer = ? or benutzer = ?)";
        sql += " group by zeit";
        sql += " order by zeit desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1, benutzer);
            stmt.setString(2,benutzer + "+");
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTageswerte satz = new SatzTageswerte();
            	satz.setZeit(rs.getDate(1));
            	satz.setCpu(rs.getDouble(2));
            	satz.setAnzahl(rs.getInt(3));
            	satz.setBenutzer(benutzer);
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTageswerte:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTageswerte> selectTageswerteBefehl(String benutzer,Date datum) 
    {
    	benutzer = benutzer.strip();
    	if (con == null) connect();
    	ArrayList<SatzTageswerte> erg = new ArrayList<SatzTageswerte>();
        ResultSet rs = null;
        String sql = "Select zeit,cpu,anzahl,benutzer,befehl";
        sql += " from tageswerte";
        sql += " where (benutzer = ? or benutzer = ?)";
        sql += " and zeit = ?";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1, benutzer);
            stmt.setString(2,benutzer + "+");
            stmt.setDate(3,new java.sql.Date(datum.getTime()));
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTageswerte satz = new SatzTageswerte();
            	satz.setZeit(rs.getDate(1));
            	satz.setCpu(rs.getDouble(2));
            	satz.setAnzahl(rs.getInt(3));
            	satz.setBenutzer(benutzer);
            	satz.setBefehl(rs.getString(5));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTageswerteBefehl:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTageswerte> selectTageswerteSummiert() 
    {
    	if (con == null) connect();
    	ArrayList<SatzTageswerte> erg = new ArrayList<SatzTageswerte>();
        ResultSet rs = null;
        String sql = "Select sum(cpu)/sum(anzahl),sum(anzahl),benutzer";
        sql += " from tageswerte";
        sql += " group by benutzer";
        sql += " order by sum(cpu) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTageswerte satz = new SatzTageswerte();
            	satz.setCpu(rs.getDouble(1));
            	satz.setAnzahl(rs.getInt(2));
            	satz.setBenutzer(rs.getString(3));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTageswerteSummiert:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTageswerte> selectTagessummeBenutzer(String benutzer) 
    {
    	if (con == null) connect();
       	benutzer = benutzer.strip();
    	ArrayList<SatzTageswerte> erg = new ArrayList<SatzTageswerte>();
        ResultSet rs = null;
        String sql = "Select sum(cpu)/sum(anzahl),sum(anzahl),benutzer,befehl";
        sql += " from tageswerte";
        sql += " where benutzer = ? or benutzer = ?";
        sql += " group by benutzer,befehl";
        sql += " order by sum(cpu) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,benutzer);
            stmt.setString(2,benutzer + "+");
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTageswerte satz = new SatzTageswerte();
            	satz.setCpu(rs.getDouble(1));
            	satz.setAnzahl(rs.getInt(2));
            	satz.setBenutzer(rs.getString(3));
            	satz.setBefehl(rs.getString(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTagessummeBenutzer:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatrawSummiert(String datum) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select count(*),sum(dauer),pfad,sum(cpu)";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " group by pfad";
        sql += " order by sum(dauer) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(rs.getInt(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setPfad(rs.getString(3));
            	satz.setDatum(datum);
            	satz.setCpu(rs.getInt(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatrawSummiert:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatrawDetail(String datum,String pfad) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,pfad,ip,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and pfad = ?";
        sql += " order by datum desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setString(2, pfad);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(1);
            	satz.setDauer(rs.getInt(2));
            	satz.setPfad(rs.getString(3));
            	satz.setDatum(rs.getString(1));
            	satz.setIp(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatrawDetail:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatStundenweise(String datum) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select count(*),substring(datum,13,2),sum(dauer),sum(cpu)";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " group by substring(datum,13,2)";
        sql += " order by substring(datum,13,2)";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(rs.getInt(1));
            	satz.setDauer(rs.getInt(3));
            	satz.setDatum(rs.getString(2));
            	satz.setCpu(rs.getInt(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatStundenweise:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatStatusStundenweise(String datum,int status) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select count(*),substring(datum,13,2),sum(dauer),sum(cpu)";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and status = ?";
        sql += " group by substring(datum,13,2)";
        sql += " order by substring(datum,13,2)";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setInt(2,status);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(rs.getInt(1));
            	satz.setDauer(rs.getInt(3));
            	satz.setDatum(rs.getString(2));
            	satz.setCpu(rs.getInt(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatStatusStundenweise:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatStatusMinutenweise(String datum,String stunde,int status) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select count(*),substring(datum,16,2),sum(dauer),sum(cpu)";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and status = ?";
        sql += " and substring(datum,13,2) = ?";
        sql += " group by substring(datum,16,2)";
        sql += " order by substring(datum,16,2)";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setInt(2,status);
            stmt.setString(3,stunde);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(rs.getInt(1));
            	satz.setDauer(rs.getInt(3));
            	satz.setDatum(rs.getString(2));
            	satz.setCpu(rs.getInt(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatStatusMinutenweise:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatStatusCodes(String datum) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select count(*),status,sum(dauer),sum(cpu)";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " group by status";
        sql += " order by sum(dauer) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(rs.getInt(1));
            	satz.setStatus(rs.getInt(2));
            	satz.setDauer(rs.getInt(3));
            	satz.setCpu(rs.getInt(4));
            	satz.setDatum(datum);
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatStatusCodes:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatMinutenweise(String datum,String stunde) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select count(*),substring(datum,16,2),sum(dauer),sum(cpu)";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and substring(datum,13,2) = ?";
        sql += " group by substring(datum,16,2)";
        sql += " order by substring(datum,16,2)";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setString(2, stunde);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(rs.getInt(1));
            	satz.setDauer(rs.getInt(3));
            	satz.setDatum(stunde + ":" + rs.getString(2));
            	satz.setCpu(rs.getInt(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatMinutenweise:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatInterval(String datum,String stunde) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,pfad,ip,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and substring(datum,13,2) = ?";
        sql += " order by datum";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setString(2,stunde);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setDatum(rs.getString(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setPfad(rs.getString(3));
            	satz.setIp(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatInterval:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatIP(String datum,String stunde) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select count(*),sum(dauer),ip,sum(cpu)";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and substring(datum,13,2) = ?";
        sql += " group by ip";
        sql += " order by sum(dauer) desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setString(2,stunde);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setAnzahl(rs.getInt(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setIp(rs.getString(3));
            	satz.setDatum(datum + "--" + stunde);
            	satz.setCpu(rs.getInt(4));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatIP:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatIPDetail(String datum,String stunde,String ip) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,ip,pfad,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and substring(datum,13,2) = ?";
        sql += " and ip = ?";
        sql += " order by datum desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setString(2,stunde);
            stmt.setString(3,ip);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setDatum(rs.getString(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setIp(rs.getString(3));
            	satz.setPfad(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatIPDetail:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatStatusDetail(String datum,int status) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,ip,pfad,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and status = ?";
        sql += " order by datum desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setInt(2,status);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setDatum(rs.getString(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setIp(rs.getString(3));
            	satz.setPfad(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatStatusDetail:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatStatusMinutenweiseDetail(int status,String datum,String stunde,String minute) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,ip,pfad,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and status = ?";
        sql += " and substring(datum,13,2) = ?";
        sql += " and substring(datum,16,2) = ?";
        sql += " order by datum desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setInt(2,status);
            stmt.setString(3, stunde);
            stmt.setString(4, minute);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setDatum(rs.getString(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setIp(rs.getString(3));
            	satz.setPfad(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatStatusMinutenweiseDetail:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatStatusStundenweiseDetail(int status,String datum,String stunde) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,ip,pfad,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and status = ?";
        sql += " and substring(datum,13,2) = ?";
        sql += " order by datum desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setInt(2,status);
            stmt.setString(3, stunde);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setDatum(rs.getString(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setIp(rs.getString(3));
            	satz.setPfad(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatStatusStundenweiseDetail:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatPfad(String datum,String pfad) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,ip,pfad,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and pfad = ?";
        sql += " order by datum desc";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setString(2,pfad);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setDatum(rs.getString(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setIp(rs.getString(3));
            	satz.setPfad(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatPfad:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
    public ArrayList<SatzTomcatraw> selectTomcatIntervalMinute(String datum,String minute) 
    {
    	if (con == null) connect();
    	ArrayList<SatzTomcatraw> erg = new ArrayList<SatzTomcatraw>();
        ResultSet rs = null;
        String sql = "Select datum,dauer,pfad,ip,status,cpu";
        sql += " from tomcatraw";
        sql += " where substring(datum,0,11) = ?";
        sql += " and substring(datum,13,5) = ?";
        sql += " order by datum";
        try 
        {
            stmt = con.prepareStatement(sql);
            stmt.setString(1,datum);
            stmt.setString(2,minute);
            rs = stmt.executeQuery();
            while (rs.next())
            {
            	SatzTomcatraw satz = new SatzTomcatraw();
            	satz.setDatum(rs.getString(1));
            	satz.setDauer(rs.getInt(2));
            	satz.setPfad(rs.getString(3));
            	satz.setIp(rs.getString(4));
            	satz.setStatus(rs.getInt(5));
            	satz.setCpu(rs.getInt(6));
            	erg.add(satz);
            }
            rs.close();
            stmt.close();
        } 
        catch (Exception e) 
        {
            protokol.write("Postgresql:selectTomcatIntervalMinute:Exception:");
            protokol.write(e.toString());
        }
        return erg;
    }
}
