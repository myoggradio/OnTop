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
public class SammelnStundeMinuteServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	ServletContext context = this.getServletContext();
    	Protokol protokol = new Protokol(context);
    	Object obj = session.getAttribute("sammelnstundenweisetageminus");
    	int tage = 0;
    	if (obj != null)
    	{
    		tage = (int)obj;
    	}
    	String stunde = req.getParameter("stunde");
    	if (stunde == null) 
    	{
       		protokol.write("SammelnStundeMinuteServlet:doGet:stunde ist null");
    		stunde = "12";
    	}
    	int istunde = Integer.parseInt(stunde);
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> sammelnstundeminute = postgresql.selectSammelnStundeMinute(tage,istunde);
    	postgresql.close();
    	session.setAttribute("sammelnstundeminute",sammelnstundeminute);
   	   	resp.sendRedirect("sammelnstundeminute.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}
