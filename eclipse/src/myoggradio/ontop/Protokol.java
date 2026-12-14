package myoggradio.ontop;
import java.util.*;
import java.text.*;
public class Protokol 
{
	private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ");
	public static void write(String s)
	{
		String prefix = sdf.format(new Date());
		System.out.println(prefix + s);
	}
}
