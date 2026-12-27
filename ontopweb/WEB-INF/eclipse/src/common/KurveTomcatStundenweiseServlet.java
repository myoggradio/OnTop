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
public class KurveTomcatStundenweiseServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	String datum = (String)session.getAttribute("tomcatdatum");
    	Postgresql postgresql = new Postgresql(context);
       	ArrayList<SatzTomcatraw> saetze = postgresql.selectTomcatStundenweise(datum);
    	postgresql.close();
    	try
    	{
    		XYSeries anzahl = new XYSeries("Anzahl");
    		XYSeries dauer = new XYSeries("Dauer");
    		XYSeries cpu = new XYSeries("CPU");
  	    	for (int i=0;i<saetze.size();i++)
	    	{
	    		SatzTomcatraw satz = saetze.get(i);
	    		int idauer = satz.getDauer();
	    		int icpu = satz.getCpu();
	    		int ianzahl = satz.getAnzahl();
	    		String sdatum = satz.getDatum();
	    		int idatum = Integer.parseInt(sdatum);
	    		anzahl.add(idatum,ianzahl);
	    		dauer.add(idatum,idauer);
	    		cpu.add(idatum,icpu);
	    	}
	    	XYSeriesCollection dataset = new XYSeriesCollection();
	    	dataset.addSeries(anzahl);
	    	dataset.addSeries(dauer);
	    	dataset.addSeries(cpu);
	    	OutputStream out = resp.getOutputStream();
	    	JFreeChart chart = ChartFactory.createXYLineChart("Anzahl/Dauer","Stunde","",dataset);
	    	resp.setContentType("image/png");
	    	ChartUtils.writeChartAsPNG(out, chart, 580,400);
	    	out.close();
    	}
    	catch (Exception e)
    	{
    		context.log("KurveTomcatStundenweiseServlet:doGet:Exception 2:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}