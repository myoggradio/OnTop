package common;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.chart.ChartUtils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class KurveTageswerteServlet extends HttpServlet
{
    @SuppressWarnings("unchecked")
	@Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	ArrayList<SatzTageswerte> saetze = (ArrayList<SatzTageswerte>)session.getAttribute("tageswerte");
      	try
    	{
    		DefaultCategoryDataset cpu = new DefaultCategoryDataset();
  	    	for (int i=0;i<saetze.size();i++)
	    	{
	    		SatzTageswerte satz = saetze.get(i);
	    		double dcpu = satz.getCpu();
	    		Date zeit = satz.getZeit();
	    		DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
	    		String sdatum = format.format(zeit);
	    		String benutzer = satz.getBenutzer();
	    		cpu.addValue(dcpu,benutzer,sdatum);
	    	}
  	    	JFreeChart barChart = ChartFactory.createBarChart(
  	    	         "Tageswerte",           
  	    	         "Datum",            
  	    	         "CPU",            
  	    	         cpu,          
  	    	         PlotOrientation.VERTICAL,           
  	    	         true, true, false);
	    	OutputStream out = resp.getOutputStream();
	    	resp.setContentType("image/png");
	    	ChartUtils.writeChartAsPNG(out, barChart, 580,400);
	    	out.close();
    	}
    	catch (Exception e)
    	{
    		context.log("KurveTageswerteServlet:doGet:Exception 2:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}