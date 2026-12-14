package myoggradio.ontop;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;

public class Tomcatauswertung extends Thread
{
	public void run()
	{
		boolean ok = true;
		while(ok)
		{
			try
			{
				Postgres postgres = new Postgres();
				long inserted = 0;
				File dir = new File(Parameter.fileprefix);
				File[] files = dir.listFiles();
				for (int i=0;i<files.length;i++)
				{
					File file = files[i];
					if (file != null)
					{
						String name = file.getName();
						if (name.length() > 13)
						{
							String prefix = name.substring(0,13);
							if (prefix.equals("MessFilter-20"))
							{
								Protokol.write("Tomcatauswertung:found:" + file.getAbsolutePath());
								String words[] = name.split("-");
								if (words.length == 6)
								{
									String sjahr = words[1];
									String smonat = words[2];
									String stag = words[3];
									int jahr = Integer.parseInt(sjahr);
									int monat = Integer.parseInt(smonat);
									int tag = Integer.parseInt(stag);
									LocalDate jetzt = LocalDate.now();
									boolean vonheute = false;
									if (jahr == jetzt.getYear())
									{
										if (monat == jetzt.getMonthValue())
										{
											if (tag == jetzt.getDayOfMonth())
											{
												vonheute = true;
											}
										}
									}
									if (!vonheute)
									{
										BufferedReader br = new BufferedReader(new FileReader(file));
										String satz = br.readLine();
										while (satz!=null)
										{
											String[] worte = satz.split(":");
											if (worte.length == 4)
											{
												String datum = worte[0];
												String dauer = worte[2];
												int idauer = Integer.parseInt(dauer);
												String pfad = worte[3];
												try
												{
													inserted++;
													postgres.insertTomcatRaw(datum,idauer,pfad);
												}
												catch (Exception e)
												{
													Protokol.write("Tomcatauswertung:run:Exception:");
													Protokol.write(e.toString());
												}
											}
											satz = br.readLine();
										}
										br.close();
										file.delete();
										//
										// Hier fehlt die weitere Verarbeitung
										//
									}
								}
								else
								{
									Protokol.write("Tomcatauswertung:FilePart not = 6:" + words.length);
								}
							}
						}
					}
				}
				if (inserted > 0) postgres.close();
				Protokol.write("Tomcatauswertung:inserted:" + inserted);
				Thread.sleep(1000 * 60 * 60); // Eine Stunde schlafen
			}
			catch (Exception e)
			{
				Protokol.write("Tagesauswertung:run:Exception:");
				Protokol.write(e.toString());
				try
				{
					Thread.sleep(1000 * 60 * 60); // Eine Stunde schlafen
				}
				catch (Exception ex)
				{
					
				}
			}
		}
	}
}
