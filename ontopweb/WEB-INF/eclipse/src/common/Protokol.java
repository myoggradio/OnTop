package common;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;

public class Protokol 
{
	public void write(String s)
	{
		System.out.println(s);
		File file = new File("/home/christian/pgAdressen.log");
		try
		{
			Writer wrt = new FileWriter(file,true);
			BufferedWriter bw = new BufferedWriter(wrt);
			bw.write(s + "\n");
			bw.close();
		}
		catch (Exception e)
		{
			System.out.println(e.toString());
		}
	}
}
