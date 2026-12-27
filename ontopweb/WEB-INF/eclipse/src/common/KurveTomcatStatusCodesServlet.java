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
public class KurveTomcatStatusCodesServlet extends HttpServlet
{
    @SuppressWarnings("unchecked")
	@Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	ServletContext context = this.getServletContext();
    	HttpSession session = req.getSession();
    	ArrayList<SatzTomcatraw> saetze = (ArrayList<SatzTomcatraw>)session.getAttribute("tomcatstatuscodes");
      	try
    	{
    		@SuppressWarnings("rawtypes")
			DefaultPieDataset dataset = new DefaultPieDataset<>();
    		int anzahl = 0;
  	    	for (int i=0;i<saetze.size();i++)
	    	{
  	    		anzahl++;
  	    		if (anzahl > Parameter.maxpiechart) break;
	    		SatzTomcatraw satz = saetze.get(i);
	    		int dauer = satz.getDauer();
	    		int status = satz.getStatus();
	    		dataset.setValue("" + status,dauer);
	    	}
	    	OutputStream out = resp.getOutputStream();
	    	JFreeChart chart = ChartFactory.createPieChart("Dauer",dataset);
	    	resp.setContentType("image/png");
	    	ChartUtils.writeChartAsPNG(out, chart, 580,400);
	    	out.close();
    	}
    	catch (Exception e)
    	{
    		context.log("KurveTomcatStatusCodesServlet:doGet:Exception 2:");
    		context.log(e.toString());
    	}
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}