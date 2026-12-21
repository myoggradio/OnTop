package common;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
public class CpuGrafischServlet extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	req.setCharacterEncoding("UTF-8"); // Wichtig !!!
    	HttpSession session = req.getSession();
    	//ServletContext context = this.getServletContext();
    	String tage = req.getParameter("grafischtageminus");
    	if (tage == null) tage = "0";
    	if (tage.contentEquals("")) tage = "0";
    	int tageminus = Integer.parseInt(tage);
     	session.setAttribute("grafischtageminus",tageminus);
   	   	resp.sendRedirect("cpugrafisch.jsp");
    }
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
    	doGet(req,resp);
    }
}