package common;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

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
public class KurveTomcatStatusMinutenweiseServlet extends HttpServlet
{
    @SuppressWarnings("unchecked")
	@Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	ArrayList<SatzTomcatraw> saetze = (ArrayList<SatzTomcatraw>)session.getAttribute("tomcatstatusminutenweise");
      	try
    	{
    		DefaultCategoryDataset cpu = new DefaultCategoryDataset();
  	    	for (int i=0;i<saetze.size();i++)
	    	{
	    		SatzTomcatraw satz = saetze.get(i);
	    		double ddauer = satz.getDauer();
	    		double dcpu = satz.getCpu();
	    		String sdatum = satz.getDatum();
	    		cpu.addValue(ddauer,"Dauer",sdatum);
	    		cpu.addValue(dcpu,"CPU",sdatum);
	    	}
  	    	JFreeChart barChart = ChartFactory.createBarChart(
  	    	         "Stunde Minute",           
  	    	         "Minute",            
  	    	         "Dauer/CPU",            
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
    		context.log("KurveTomcatStatusMinutenweiseServlet:doGet:Exception:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}