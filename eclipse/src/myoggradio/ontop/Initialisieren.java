package myoggradio.ontop;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;

public class Initialisieren 
{
	private File ini = null;
	public Initialisieren(String pfad)
	{
		ini = new File(pfad);
	}
	public void start()
	{
		try 
		{
			Reader rdr = new FileReader(ini);
			BufferedReader br = new BufferedReader(rdr);
			String satz = br.readLine();
			while (satz != null)
			{
				auswert(satz);
				satz = br.readLine();
			}
			br.close();
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	public void auswert(String satz)
	{
		String[] worte = satz.split("=");
		if (worte.length == 2)
		{
			String parm = worte[0];
			String wert = worte[1];
			Protokol.write(parm + "=" + wert);
			if (parm.equals("fileprefix")) Parameter.fileprefix = wert;
			if (parm.equals("pbenutzer")) Parameter.pbenutzer = wert;
			if (parm.equals("ppasswort")) Parameter.ppasswort = wert;
			if (parm.equals("purl")) Parameter.purl = wert;
			if (parm.equals("pdriver")) Parameter.pdriver = wert;
			if (parm.equals("sleeptime")) Parameter.sleeptime = Integer.parseInt(wert);
			if (parm.equals("maxanzahl")) Parameter.maxanzahl = Integer.parseInt(wert);
			if (parm.equals("mincpu")) Parameter.mincpu = Double.parseDouble(wert);
		}
	}
}
