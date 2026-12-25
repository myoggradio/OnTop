package common;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
public class TageswerteBefehlServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	ServletContext context = this.getServletContext();
    	String benutzer = req.getParameter("benutzer");
    	if (benutzer == null) benutzer = "root";
    	String zeit = req.getParameter("zeit");
    	if (zeit == null) zeit = "2026-12-24";   	
    	DateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.GERMAN);
    	Date date = new Date();
		try 
		{
			date = format.parse(zeit);
		} 
		catch (ParseException e) 
		{
			context.log("TageswerteBefehlServlet:doGet:Exception:");
			context.log(e.toString());
		}
     	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzTageswerte> tageswerte = postgresql.selectTageswerteBefehl(benutzer,date);
    	postgresql.close();
    	session.setAttribute("tageswertebefehl",tageswerte);
   	   	resp.sendRedirect("tageswertebefehl.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}