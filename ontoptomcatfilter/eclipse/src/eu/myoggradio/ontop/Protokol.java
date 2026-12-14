package eu.myoggradio.ontop;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
public class Protokol 
{
	private DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd--hh");
	private DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd--hh-mm-ss");
	public Protokol()
	{

	}
	public void write(String s,String fileprefix)
	{
		if (fileprefix != null)
		{
			try 
			{
				Date jetzt = new Date();
				String datum = df1.format(jetzt);
				String prefix = df2.format(jetzt);
				Writer wrt = new FileWriter(new File(fileprefix + "/MessFilter-" + datum +  ".log"),true);
				wrt.write(prefix  + ":" + s + "\n");
				wrt.close();
			} 
			catch (IOException e) 
			{
	
			}
		}
	}
}
