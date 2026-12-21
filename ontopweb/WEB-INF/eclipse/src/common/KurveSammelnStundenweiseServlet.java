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
public class KurveSammelnStundenweiseServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	int tageminus = 0;
    	Object obj = session.getAttribute("sammelnstundenweisetageminus");
    	if (obj != null) tageminus = (int)obj;
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> saetze = postgresql.selectSammelnStundenweise(tageminus);
    	postgresql.close();
    	try
    	{
    		XYSeries cpu = new XYSeries("CPU");
    		XYSeries mem = new XYSeries("MaxMem");
  	    	for (int i=0;i<saetze.size();i++)
	    	{
	    		SatzSammeln satz = saetze.get(i);
	
	    		double dcpu = satz.getCpu();
	    		double dmem = satz.getMem();
	    		//int ianzahl = satz.getAnzahl();
	    		String sdatum = satz.getBefehl();
	    		int datum = Integer.parseInt(sdatum);
	    		cpu.add(datum,dcpu);
	    		mem.add(datum,dmem);
	    	}
	    	XYSeriesCollection dataset = new XYSeriesCollection();
	    	dataset.addSeries(cpu);
	    	dataset.addSeries(mem);
	    	OutputStream out = resp.getOutputStream();
	    	JFreeChart chart = ChartFactory.createXYLineChart("CPU","Stunde","",dataset);
	    	resp.setContentType("image/png");
	    	ChartUtils.writeChartAsPNG(out, chart, 580,400);
	    	out.close();
    	}
    	catch (Exception e)
    	{
    		context.log("KurveSammelnStundenweiseServlet:doGet:Exception 2:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}