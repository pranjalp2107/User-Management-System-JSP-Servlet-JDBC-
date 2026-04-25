package servlet;
import javax.servlet.http.*;
import java.io.*;
import dao.UserDAO;

public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest req,HttpServletResponse res)
    throws IOException{
        int id=Integer.parseInt(req.getParameter("id"));
        UserDAO.delete(id);
        res.sendRedirect("display.jsp");
    }
}