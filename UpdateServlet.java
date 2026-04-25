package servlet;
import javax.servlet.http.*;
import java.io.*;
import model.User;
import dao.UserDAO;

public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doPost(HttpServletRequest req,HttpServletResponse res)
    throws IOException{

        User u=new User();
        u.setId(Integer.parseInt(req.getParameter("id")));
        u.setName(req.getParameter("name"));
        u.setEmail(req.getParameter("email"));
        u.setPassword(req.getParameter("password"));

        UserDAO.update(u);
        res.sendRedirect("display.jsp");
    }
}
