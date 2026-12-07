package myoggradio.ontop;

public class Tagesauswertung extends Thread
{
	public void run()
	{
		boolean ok = true;
		while(ok)
		{
			try
			{
				Postgres postgres = new Postgres();
				postgres.delete();
				postgres.insert_select();
				postgres.close();
				Thread.sleep(1000 * 60 * 60 * 24); // Einen Tag schlafen
			}
			catch (Exception e)
			{
				Protokol.write("Tagesauswertung:run:Exception:");
				Protokol.write(e.toString());
			}
		}
	}
}
