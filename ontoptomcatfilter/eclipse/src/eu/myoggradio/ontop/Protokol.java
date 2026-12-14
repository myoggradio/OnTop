package eu.myoggradio.ontop;
import java.io.Writer;
import java.util.Date;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
public class Protokol 
{
	public Protokol()
	{

	}
	public void write(String s)
	{
		try 
		{
			Writer wrt = new FileWriter(new File("/home/christian/git/OnTop/MessFilter.log"),true);
			wrt.write(s + "\n");
			wrt.close();
		} 
		catch (IOException e) 
		{

		}
	}
}
