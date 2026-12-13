package common;

import java.sql.Date;

public class SatzTageswerte 
{
	private Date zeit = null;
	private int anzahl = 0;
	private double cpu = 0.0;
	private String benutzer = "";
	private String befehl = "";
	public void setZeit(Date date)
	{
		zeit = date;
	}
	public void setAnzahl(int i)
	{
		anzahl = i;
	}
	public void setCpu(double d)
	{
		cpu = d;
	}
	public void setBenutzer(String s)
	{
		benutzer = s;
	}
	public void setBefehl(String s)
	{
		befehl = s;
	}
	public Date getZeit()
	{
		return zeit;
	}
	public int getAnzahl()
	{
		return anzahl;
	}
	public double getCpu()
	{
		return cpu;
	}
	public String getBenutzer()
	{
		return benutzer;
	}
	public String getBefehl()
	{
		return befehl;
	}
}
