package common;

import java.sql.Timestamp;

public class SatzSammeln
{
	private Timestamp zeit = null;
	private int anzahl = 1;
	private double cpu = 0.0;
	private double mem = 0.0;
	private String benutzer = "";
	private String befehl = "";
	public void setZeit(Timestamp ts)
	{
		zeit = ts;
	}
	public void setAnzahl(int i)
	{
		anzahl = i;
	}
	public void setCpu(double d)
	{
		cpu = d;
	}
	public void setMem(double d)
	{
		mem = d;
	}
	public void setBenutzer(String s)
	{
		benutzer = s;
	}
	public void setBefehl(String s)
	{
		befehl = s;
	}
	public Timestamp getZeit()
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
	public double getMem()
	{
		return mem;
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
