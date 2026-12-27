package common;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.chart.ChartUtils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class KurveSammelnSummiertServlet extends HttpServlet
{
    @SuppressWarnings("unchecked")
	@Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	int  tage = (int)session.getAttribute("sammelntageminus");
    	Postgresql postgresql = new Postgresql(context);
       	ArrayList<SatzSammeln> saetze = postgresql.selectSammelnSummiertKurve(tage);
    	postgresql.close();
      	try
    	{
    		@SuppressWarnings("rawtypes")
			DefaultPieDataset dataset = new DefaultPieDataset<>();
    		int anz = 0;
  	    	for (int i=0;i<saetze.size();i++)
	    	{
  	    		anz++;
  	    		if (anz > Parameter.maxpiechart) break;
	    		SatzSammeln satz = saetze.get(i);
	    		double dcpu = satz.getCpu();
	    		int anzahl = satz.getAnzahl();
	    		dcpu = dcpu * ((double)anzahl);
	    		String benutzer = satz.getBenutzer();
	    		dataset.setValue(benutzer,dcpu);
	    	}
	    	OutputStream out = resp.getOutputStream();
	    	JFreeChart chart = ChartFactory.createPieChart("CPU",dataset);
	    	resp.setContentType("image/png");
	    	ChartUtils.writeChartAsPNG(out, chart, 580,400);
	    	out.close();
    	}
    	catch (Exception e)
    	{
    		context.log("KurveSammelnSummiertServlet:doGet:Exception 2:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}