package common;

import jakarta.servlet.ServletContext;

public class Protokol 
{
	private ServletContext context = null;
	public Protokol(ServletContext context)
	{
		this.context = context;
	}
	public void write(String s)
	{
		context.log(s);
	}
}
