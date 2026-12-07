package myoggradio.ontop;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;

public class Verarbeitung 
{
	public void start()
	{
		boolean ok = true;
		while(ok)
		{
			try
			{
				Thread.sleep(Parameter.sleeptime);
				ArrayList<String> txt = topbatch();
				topauswert(txt);
			}
			catch (Exception e)
			{
				Protokol.write("Verarbeitung:start:Exception:");
				Protokol.write(e.toString());
			}
		}
	}
	public void topauswert(ArrayList<String> txt)
	{
		boolean start = false;
		boolean auswert = false;
		int anzahl = 0;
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
						start = true;
						auswert = true;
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
						String smem = satz.substring(56,60);
						smem = smem.replaceAll(",",".");
						double mem = Double.parseDouble(smem);
						String sbefehl = satz.substring(71,n);
						Protokol.write(cpu + "/" + mem + "!" + suser + "#" + sbefehl);
					}
				}
			}
		}
	}
	public ArrayList<String> topbatch()
	{
		ArrayList<String> erg = new ArrayList<String>();
		ArrayList<String> cmds = new ArrayList<String>();
		cmds.add("top");
		cmds.add("-b");
		cmds.add("-o");
		cmds.add("+%CPU");
		cmds.add("-n");
		cmds.add("1");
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
