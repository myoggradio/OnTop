package eu.myoggradio.ontop;
import java.io.IOException;
import jakarta.servlet.*; 
import jakarta.servlet.http.HttpServletRequest;
public class MessFilter implements Filter
{
	private String fileprefix = null;
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException 
	{
		try
		{
			Protokol protokol = new Protokol();
			HttpServletRequest hrequest = (HttpServletRequest) request;
			String pfad = hrequest.getContextPath() + hrequest.getServletPath();
			long anfang = System.currentTimeMillis();
			chain.doFilter(request, response);  
			long ende = System.currentTimeMillis();
			long dauer = ende - anfang;
			if (dauer > 15) protokol.write("MessFilter:" + dauer + ":" + pfad,fileprefix);
		}
		catch (Exception e)
		{
			
		}
	}
	public void init(FilterConfig config)
	{
		fileprefix = config.getInitParameter("fileprefix");
	}
}