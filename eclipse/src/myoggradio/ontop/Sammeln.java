package myoggradio.ontop;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.sql.Timestamp;
import java.util.ArrayList;

public class Sammeln extends Thread
{
	public void run()
	{
		boolean ok = true;
		while(ok)
		{
			try
			{
				ArrayList<String> txt = topbatch();
				topauswert(txt);
				// Thread.sleep(Parameter.sleeptime); Entfaellt, da top schon wartet
			}
			catch (Exception e)
			{
				Protokol.write("Verarbeitung:run:Exception:");
				Protokol.write(e.toString());
			}
		}
	}
	public void topauswert(ArrayList<String> txt)
	{
		Postgres postgres = new Postgres();
		Timestamp zeit = new Timestamp(System.currentTimeMillis());
		int anzahl_pid = 0;
		int anzahl_insert = 0;
		boolean start = false;
		boolean auswert = false;
		int anzahl = 0;
		double gcpu = 0.0;
		for (int i=0;i<txt.size();i++)
		{
			String satz = txt.get(i);
			if (!start)
			{
				if (satz.length() > 7)
				{
					String anfang = satz.substring(0,7);
					if (anfang.equals("    PID"))
					{
						anzahl_pid++;
						if (anzahl_pid == 2)
						{
							start = true;
							auswert = true;
						}
						Protokol.write("Verarbeitung:topauswert:Start gefunden");
					}
				}
			}
			if (start)
			{
				anzahl++;
				if (anzahl > Parameter.maxanzahl) auswert = false;
				if (auswert && anzahl > 1)
				{
					int n = satz.length();
					if (n > 72)
					{
						String suser = satz.substring(8,16);
						String scpu = satz.substring(50,54);
						scpu = scpu.replaceAll(",",".");
						double cpu = Double.parseDouble(scpu);
						gcpu = gcpu + cpu;
						String smem = satz.substring(56,60);
						smem = smem.replaceAll(",",".");
						double mem = Double.parseDouble(smem);
						String sbefehl = satz.substring(71,n);
						if (cpu > Parameter.mincpu)
						{
							// Protokol.write(cpu + "/" + mem + "!" + suser + "#" + sbefehl);
							postgres.insert(zeit,cpu,mem,suser,sbefehl);
							anzahl_insert++;
						}
					}
				}
			}
		}
		postgres.insertCPU(zeit,gcpu);
		postgres.close();
		Protokol.write("Sammeln:topauswert:Anzahl Insert: " + anzahl_insert);
	}
	public ArrayList<String> topbatch()
	{
		ArrayList<String> erg = new ArrayList<String>();
		ArrayList<String> cmds = new ArrayList<String>();
		cmds.add("top");
		cmds.add("-b"); //Batch
		cmds.add("-c"); //Vollstaendige Kommandos
		cmds.add("-H"); //Zeigt Threads an
		cmds.add("-d"); //Dauer in Sekunden
		cmds.add("" + (Parameter.sleeptime / 1000));
		cmds.add("-w"); //Breite der Ausgabe
		cmds.add("320"); //maximale Breite ist 512
		cmds.add("-o"); //Sortiert
		cmds.add("+%CPU"); //nach CPU absteigend
		cmds.add("-n"); //Anzahl Ausfuehrungen
		cmds.add("2");
		ProcessBuilder pb = new ProcessBuilder(cmds);
		try
		{
			Process p = pb.start();
			InputStream ein = p.getInputStream();
			Reader rdr = new InputStreamReader(ein);
			BufferedReader br = new BufferedReader(rdr);
			String satz = br.readLine();
			while (satz != null)
			{
				erg.add(satz);
				satz = br.readLine();
			}
			int rc = p.waitFor();
			Protokol.write("Verarbeitung:topbatch:RC:" + rc);
		}
		catch (Exception e)
		{
			Protokol.write("Verarbeitung:topbatch:Exception:");
			Protokol.write(e.toString());
		}
		return erg;
	}
}
