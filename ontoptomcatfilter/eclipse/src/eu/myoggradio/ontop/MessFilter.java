package eu.myoggradio.ontop;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import jakarta.servlet.*; 
import jakarta.servlet.http.HttpServletRequest;
public class MessFilter implements Filter
{
	private DateFormat df = new SimpleDateFormat("yyyy-MM-dd--hh-mm-ss");
	private ServletContext context = null;
	private String pbenutzer = null;
	private String ppasswort = null;
	private String purl = null;
	private String pdriver = null;
	private int minmillis = 0;
	private Postgres postgres = null;
	private static int anzahlstarts = 0;
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException 
	{
		try
		{
			HttpServletRequest hrequest = (HttpServletRequest) request;
			String pfad = hrequest.getContextPath() + hrequest.getServletPath();
			long anfang = System.currentTimeMillis();
			chain.doFilter(request, response);  
			long ende = System.currentTimeMillis();
			long dauer = ende - anfang;
			if (dauer >= minmillis) postgres.insertTomcatRaw(df.format(new Date()),(int)dauer, pfad);;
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
		pbenutzer = config.getInitParameter("pbenutzer");
		ppasswort = config.getInitParameter("ppasswort");
		purl = config.getInitParameter("purl");
		pdriver = config.getInitParameter("pdriver");
		String x = config.getInitParameter("minmillis");
		if (x != null) minmillis = Integer.parseInt(x);
		anzahlstarts++;
		context.log("MessFilter:init:Anzahl Starts:" + anzahlstarts);
		postgres = new Postgres(context,pbenutzer,ppasswort,purl,pdriver);
		if (anzahlstarts == 1) postgres.init();
	}
	@Override
	public void destroy()
	{
		// postgres.close();
	}
}