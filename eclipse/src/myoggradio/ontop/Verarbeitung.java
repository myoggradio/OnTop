package myoggradio.ontop;

import java.io.InputStream;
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
				String txt = topbatch();
				topauswert(txt);
			}
			catch (Exception e)
			{
				Protokol.write("Verarbeitung:start:Exception:");
				Protokol.write(e.toString());
			}
		}
	}
	public void topauswert(String txt)
	{
		// Protokol.write(txt);
	}
	public String topbatch()
	{
		String erg = "noresult";
		ArrayList<String> cmds = new ArrayList<String>();
		cmds.add("top");
		cmds.add("-b");
		cmds.add("-n");
		cmds.add("1");
		ProcessBuilder pb = new ProcessBuilder(cmds);
		try
		{
			Process p = pb.start();
			InputStream ein = p.getInputStream();
			byte[] puffer = ein.readAllBytes();
			erg = new String(puffer);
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
