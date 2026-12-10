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
public class SammelnBenutzerStundenweiseServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	ServletContext context = this.getServletContext();
    	String benutzer = req.getParameter("benutzer");
    	if (benutzer == null) benutzer = "root";
    	Object obj = session.getAttribute("sammelntageminus");
    	int tageminus = 0;
    	if (obj != null) tageminus = (int)obj;
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> sammelnbenutzer = postgresql.selectSammelnBenutzerStundenweise(benutzer,tageminus);
    	postgresql.close();
    	session.setAttribute("sammelnbenutzerstundenweise",sammelnbenutzer);
   	   	resp.sendRedirect("sammelnbenutzerstundenweise.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}