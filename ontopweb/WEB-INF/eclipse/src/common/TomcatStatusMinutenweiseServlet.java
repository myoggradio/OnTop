package common;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
public class TomcatStatusMinutenweiseServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	int status = (int)session.getAttribute("tomcatstatus");
    	ServletContext context = this.getServletContext();
    	String datum = req.getParameter("datum");
    	if (datum == null) 
    	{
    		Date jetzt = new Date();
    		DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    		datum = df.format(jetzt);
    	}
    	String stunde = req.getParameter("stunde");
     	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzTomcatraw> tomcat = postgresql.selectTomcatStatusMinutenweise(datum,stunde,status);
    	postgresql.close();
    	session.setAttribute("tomcatstatusminutenweise",tomcat);
    	session.setAttribute("tomcatdatum",datum);
    	session.setAttribute("tomcatstunde",stunde);
    	session.setAttribute("tomcatstatus",status);
   	   	resp.sendRedirect("tomcatstatusminutenweise.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}