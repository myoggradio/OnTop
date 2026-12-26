package common;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import org.jfree.chart.ChartUtils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class KurveSammelnBenutzerStundenweiseServlet extends HttpServlet
{
    @SuppressWarnings("unchecked")
	@Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	ArrayList<SatzSammeln> saetze = (ArrayList<SatzSammeln>)session.getAttribute("sammelnbenutzerstundenweise");
      	try
    	{
    		XYSeries cpu = new XYSeries("CPU");
  	    	for (int i=0;i<saetze.size();i++)
	    	{
	    		SatzSammeln satz = saetze.get(i);
	
	    		double dcpu = satz.getCpu();
	    		int ianzahl = satz.getAnzahl();
	    		dcpu = dcpu * ((double)ianzahl);
	    		String sdatum = satz.getBefehl();
	    		int datum = Integer.parseInt(sdatum);
	    		cpu.add(datum,dcpu);
	    	}
	    	XYSeriesCollection dataset = new XYSeriesCollection();
	    	dataset.addSeries(cpu);
	    	OutputStream out = resp.getOutputStream();
	    	JFreeChart chart = ChartFactory.createXYLineChart("CPU","Stunde","",dataset);
	    	resp.setContentType("image/png");
	    	ChartUtils.writeChartAsPNG(out, chart, 580,400);
	    	out.close();
    	}
    	catch (Exception e)
    	{
    		context.log("KurveSammelnBenutzerStundenweiseServlet:doGet:Exception 2:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}