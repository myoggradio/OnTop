package common;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.time.RegularTimePeriod;
import org.jfree.data.time.Second;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;
import org.jfree.data.time.TimeSeriesDataItem;
import org.jfree.chart.ChartUtils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class KurveServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	int tageminus = 0;
    	Object obj = session.getAttribute("grafischtageminus");
    	if (obj != null) tageminus = (int)obj;
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzCpuraw> cpuraw = postgresql.selectCpuHeute(tageminus);
    	postgresql.close();
    	try
    	{
    		// SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd:HH-mm-ss");
    		ZoneId zoneId = ZoneId.systemDefault();
    		Locale locale = Locale.of("de","DE");
    		SimpleTimeZone cet = new SimpleTimeZone(1 * 60 * 60 * 1000,"Europe/Berlin");
      		//SimpleTimeZone cet = new SimpleTimeZone(0,"Europe/Berlin");
	    	TimeSeries series = new TimeSeries("CPU");
	    	Second second = new Second();
	    	Date vorheriges = null;
	    	for (int i=0;i<cpuraw.size();i++)
	    	{
	    		SatzCpuraw satz = cpuraw.get(i);
	    		Timestamp zeit = satz.getZeit();
	    		LocalDateTime ldt = zeit.toLocalDateTime();
	    		Date date = Date.from(ldt.atZone(zoneId).toInstant());
	    		
	    		double cpu = satz.getCpu();
	    		if (date != null)
	    		{
	    			if (vorheriges != null)
	    			{
	    				long l1 = vorheriges.getTime();
	    				long l2 = date.getTime();
	    				if (l1 < l2)
	    				{
	    	    			RegularTimePeriod period = RegularTimePeriod.createInstance(second.getClass(),date,cet,locale);
	    	    			TimeSeriesDataItem item = new TimeSeriesDataItem(period,cpu);
	    	    			try
	    	    			{
	    	    				series.add(item);
	    	    			}
	    	    			catch (Exception e)
	    	    			{
	    	    		  		context.log("KurveServlet:doGet:Exception 1:");
	    	    	    		context.log(e.toString());
	    	    			}
	    				}
	    				else
	    				{
	    					context.log("KurveServlet:doGet:Zeit nicht geordnet");
	    				}
	    			}
	    		}
	    		if (date != null) vorheriges = date;
	    	}
	    	TimeSeriesCollection dataset = new TimeSeriesCollection();
	    	dataset.addSeries(series);
	    	OutputStream out = resp.getOutputStream();
	    	JFreeChart chart = ChartFactory.createTimeSeriesChart("CPU","Zeit","Prozent einer CPU",dataset,true, true, false);
	    	resp.setContentType("image/png");
	    	ChartUtils.writeChartAsPNG(out, chart, 580,400);
	    	out.close();
    	}
    	catch (Exception e)
    	{
    		context.log("KurveServlet:doGet:Exception 2:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}