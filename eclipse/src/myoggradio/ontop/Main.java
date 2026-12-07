package myoggradio.ontop;

public class Main {

	public static void main(String[] args) 
	{
		Sammeln v = new Sammeln();
		v.start();
		Tagesauswertung t = new Tagesauswertung();
		t.start();
	}
}
