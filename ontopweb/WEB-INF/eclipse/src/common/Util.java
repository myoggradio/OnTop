package common;

import java.text.NumberFormat;

public class Util 
{
	public static String round(double d)
	{
		NumberFormat nf = NumberFormat.getInstance();
		nf.setMaximumFractionDigits(1); 
		return nf.format(d);
	}
}
