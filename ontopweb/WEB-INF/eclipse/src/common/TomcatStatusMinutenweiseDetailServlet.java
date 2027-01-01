package common;
import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
public class TomcatStatusMinutenweiseDetailServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	String datum = (String)session.getAttribute("tomcatdatum");
    	String stunde = (String)session.getAttribute("tomcatstunde");
    	int status = (int)session.getAttribute("tomcatstatus");
    	ServletContext context = this.getServletContext();
    	String minute = req.getParameter("minute");
       	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzTomcatraw> tomcat = postgresql.selectTomcatStatusMinutenweiseDetail(status,datum,stunde,minute);
    	postgresql.close();
    	session.setAttribute("tomcatdetail",tomcat);
   	   	resp.sendRedirect("tomcatdetail.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}