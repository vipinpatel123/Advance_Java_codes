package myservlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class ServletOne
 */

public class ServletOne extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter pw=resp.getWriter();
		pw.println("<html>");
		pw.println("<head><title>Red Disp Demo</title></head>");
		pw.println("<body>");
		pw.println("<p>Good Morning</p>");
		RequestDispatcher rd=req.getRequestDispatcher("ServletTwo");
		rd.forward(req, resp);
		pw.println("<p>Good  Evening</p>");
	}
	

}
