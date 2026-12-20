package common;

import java.sql.Timestamp;

public class SatzCpuraw
{
	private Timestamp zeit = null;
	private double cpu = 0.0;
	public void setZeit(Timestamp ts)
	{
		zeit = ts;
	}
	public void setCpu(double d)
	{
		cpu = d;
	}
	public Timestamp getZeit()
	{
		return zeit;
	}
	public double getCpu()
	{
		return cpu;
	}
}
