package myservlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class WelcomeServlet
 */

public class WelcomeServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username=req.getParameter("username");
		resp.setContentType("text/html");
		PrintWriter pw=resp.getWriter();
		pw.println("<html>");
		pw.println("<head><title>Welcome Servlet</title></head>");
		pw.println("<body>");
		pw.println("<h3>Hello "+username+", welcome to the website!</h3>");
		pw.println("</body></html>");
		pw.close();
	}
	
}
