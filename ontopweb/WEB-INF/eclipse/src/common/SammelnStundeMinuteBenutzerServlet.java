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
public class SammelnStundeMinuteBenutzerServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	ServletContext context = this.getServletContext();
    	Protokol protokol = new Protokol(context);
    	String stundeminute = req.getParameter("stundeminute");
    	if (stundeminute == null) stundeminute = "12:00";
    	String[] worte = stundeminute.split(":");
    	int stunde = Integer.parseInt(worte[0]);
       	int minute = Integer.parseInt(worte[1]);
    	Object obj = session.getAttribute("sammelnstundenweisetageminus");
    	int tageminus = 0;
    	if (obj != null) tageminus = (int)obj;
    	else protokol.write("SammelnStundeMinuteBenutzerServlet:doGet:tageminus ist null");
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> sammelnbenutzer = postgresql.selectSammelnStundeMinuteBenutzer(tageminus,stunde,minute);
    	postgresql.close();
    	session.setAttribute("sammelnstundeminutebenutzer",sammelnbenutzer);
   	   	resp.sendRedirect("sammelnstundeminutebenutzer.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}