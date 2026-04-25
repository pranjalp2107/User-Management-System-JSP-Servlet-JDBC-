package servlet;

import java.io.*;
import javax.servlet.ServletException;   
import javax.servlet.http.*;
import model.User;
import dao.UserDAO;

public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;  

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        System.out.println(" RegisterServlet HIT");
        
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        System.out.println("Name: " + name);
        System.out.println("Email: " + email);

        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(password);

        int status = UserDAO.save(u);

        System.out.println("Insert status: " + status);

        res.sendRedirect("display.jsp");
    }
}