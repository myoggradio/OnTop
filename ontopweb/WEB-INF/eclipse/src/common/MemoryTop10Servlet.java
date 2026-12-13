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
public class MemoryTop10Servlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	ServletContext context = this.getServletContext();
    	String tage = req.getParameter("tage");
    	if (tage == null) tage = "0";
    	if (tage.contentEquals("")) tage = "0";
    	int tageminus = Integer.parseInt(tage);
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> memorytop10 = postgresql.selectMemoryTop10(tageminus);
    	postgresql.close();
    	session.setAttribute("memorytop10",memorytop10);
    	session.setAttribute("memorytop10tageminus",tageminus);
   	   	resp.sendRedirect("memorytop10.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}