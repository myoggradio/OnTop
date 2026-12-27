package eu.myoggradio.ontop;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import jakarta.servlet.*; 
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
public class MessFilter implements Filter
{
	private DateFormat df = new SimpleDateFormat("yyyy-MM-dd--HH-mm-ss");
	private ServletContext context = null;
	private int minmillis = 0;
	private boolean sammelnip = false;
	private Postgres postgres = null;
	private static int anzahlstarts = 0;
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException 
	{
		try
		{
			HttpServletRequest hrequest = (HttpServletRequest) request;
			String pfad = hrequest.getContextPath() + hrequest.getServletPath();
			String ip = "";
			if (sammelnip) ip = hrequest.getRemoteAddr();
			ThreadMXBean bean = ManagementFactory.getThreadMXBean();
			long startcpu = bean.getCurrentThreadCpuTime();
			long anfang = System.currentTimeMillis();
			chain.doFilter(request, response);  
			long ende = System.currentTimeMillis();
			long endcpu = bean.getCurrentThreadCpuTime();
			long cpu = (endcpu - startcpu) / 1000000; // in Millisekunden
			long dauer = ende - anfang;
			HttpServletResponse hresponse = (HttpServletResponse) response;
			int status = hresponse.getStatus();
			if (dauer >= minmillis) postgres.insertTomcatRaw(df.format(new Date()),(int)dauer,pfad,ip,status,(int)cpu);
		}
		catch (Exception e)
		{
			context.log("MessFilter:doFilter:Exception:");
			context.log(e.toString());
		}
	}
	@Override
	public void init(FilterConfig config)
	{
		context = config.getServletContext();
		String sx = config.getInitParameter("sammelnip");
		if (sx != null)
		{
			sx = sx.toLowerCase();
			if (sx.equals("ja")) sammelnip = true;
		}
		String x = config.getInitParameter("minmillis");
		if (x != null) minmillis = Integer.parseInt(x);
		anzahlstarts++;
		context.log("MessFilter:init:Anzahl Starts:" + anzahlstarts);
		postgres = new Postgres(context);
		postgres.init();
	}
	@Override
	public void destroy()
	{
		// postgres.close();
	}
}