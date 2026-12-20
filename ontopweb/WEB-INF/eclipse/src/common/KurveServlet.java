package common;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.util.ArrayList;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.time.Minute;
import org.jfree.data.time.RegularTimePeriod;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;
import org.jfree.data.time.TimeSeriesDataItem;
import org.jfree.chart.ChartUtilities;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class KurveServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzCpuraw> cpuraw = postgresql.selectCpuHeute();
    	postgresql.close();
    	TimeSeries series = new TimeSeries("CPU",Minute.class);
    	for (int i=0;i<cpuraw.size();i++)
    	{
    		SatzCpuraw satz = cpuraw.get(i);
    		Timestamp zeit = satz.getZeit();
    		double cpu = satz.getCpu();
    		RegularTimePeriod period = RegularTimePeriod.createInstance(getClass(),zeit,null);
    		TimeSeriesDataItem item = new TimeSeriesDataItem(period,cpu);
    		series.add(item);
    	}
    	TimeSeriesCollection dataset = new TimeSeriesCollection();
    	dataset.addSeries(series);
    	OutputStream out = resp.getOutputStream();
    	JFreeChart chart = ChartFactory.createTimeSeriesChart("CPU","Zeit","Sekunden",dataset,true, true, false);
    	resp.setContentType("image/png");
    	ChartUtilities.writeChartAsPNG(out, chart, 580,400);
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}