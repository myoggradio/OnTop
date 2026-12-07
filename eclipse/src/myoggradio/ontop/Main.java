package myoggradio.ontop;

public class Main {

	public static void main(String[] args) 
	{
		if (args.length == 1)
		{
			Initialisieren i = new Initialisieren(args[0]);
			i.start();
			Sammeln v = new Sammeln();
			v.start();
			Tagesauswertung t = new Tagesauswertung();
			t.start();
		}
		else
		{
			Protokol.write("Anzahl Argumente nicht eins sondern: " + args.length);
		}
	}
}
