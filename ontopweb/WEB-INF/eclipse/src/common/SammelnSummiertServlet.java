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
public class SammelnSummiertServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	ServletContext context = this.getServletContext();
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> sammelnsummiert = postgresql.selectSammelnSummiert();
    	postgresql.close();
    	session.setAttribute("sammelnsummiert",sammelnsummiert);
   	   	resp.sendRedirect("sammelnsummiert.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}