package common;

public class SatzTomcatraw 
{
	private String datum = "";
	private int dauer = 0;
	private String pfad = "";
	private int anzahl = 0;
	public void setAnzahl(int i)
	{
		anzahl = i;
	}
	public void setDatum(String s)
	{
		datum = s;
	}
	public void setDauer(int i)
	{
		dauer = i;
	}
	public void setPfad(String s)
	{
		pfad = s;
	}
	public String getDatum()
	{
		return datum;
	}
	public int getDauer()
	{
		return dauer;
	}
	public String getPfad()
	{
		return pfad;
	}
	public int getAnzahl()
	{
		return anzahl;
	}

}
