package mvcDemo;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ControllerServlet")
public class ControllerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if(username != null && password != null &&
        		   username.equals("admin") && password.equals("admin"))
        		{
        		    HttpSession session = request.getSession();

        		    session.setAttribute("username", username);

        		    response.sendRedirect("mvcwelcome.jsp");
        		}
        		else
        		{
        		    response.sendRedirect("mvcerror.jsp");
        		}
    }
}