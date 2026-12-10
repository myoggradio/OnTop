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
public class SammelnBenutzerServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	ServletContext context = this.getServletContext();
    	String benutzer = req.getParameter("benutzer");
    	if (benutzer == null) benutzer = "root";
    	String stunde = req.getParameter("stunde");
    	if (stunde == null) stunde = "12";
    	int std = Integer.parseInt(stunde);
    	Object obj = session.getAttribute("sammelntageminus");
    	int tageminus = 0;
    	if (obj != null) tageminus = (int)obj;
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> sammelnbenutzer = postgresql.selectSammelnBenutzer(benutzer,tageminus,std);
    	postgresql.close();
    	session.setAttribute("sammelnbenutzer",sammelnbenutzer);
   	   	resp.sendRedirect("sammelnbenutzer.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}