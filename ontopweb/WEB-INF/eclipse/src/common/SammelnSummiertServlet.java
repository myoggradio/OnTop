package common;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
    	String tage = req.getParameter("tage");
    	if (tage == null) tage = "0";
    	if (tage.contentEquals("")) tage = "0";
    	int tageminus = Integer.parseInt(tage);
       	LocalDate jetzt = LocalDate.now();
    	LocalDate  dann = jetzt.minusDays(tageminus);
    	DateTimeFormatter deFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    	String datum = dann.format(deFormatter); 
    	Postgresql postgresql = new Postgresql(context);
    	ArrayList<SatzSammeln> sammelnsummiert = postgresql.selectSammelnSummiert(tageminus);
    	postgresql.close();
    	session.setAttribute("sammelnsummiertdatum",datum);
    	session.setAttribute("sammelnsummiert",sammelnsummiert);
    	session.setAttribute("sammelntageminus",tageminus);
   	   	resp.sendRedirect("sammelnsummiert.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}