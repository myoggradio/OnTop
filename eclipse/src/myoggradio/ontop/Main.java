package myoggradio.ontop;

public class Main {

	public static void main(String[] args) 
	{
		Protokol.write("Version 0.12 - 15.12.2026");
		if (args.length == 1)
		{
			Initialisieren i = new Initialisieren(args[0]);
			i.start();
			Sammeln v = new Sammeln();
			v.start();
			Tagesauswertung t = new Tagesauswertung();
			t.start();
			//Tomcatauswertung tomcat = new Tomcatauswertung();
			//tomcat.start();
		}
		else
		{
			Protokol.write("Anzahl Argumente nicht eins sondern: " + args.length);
		}
	}
}
