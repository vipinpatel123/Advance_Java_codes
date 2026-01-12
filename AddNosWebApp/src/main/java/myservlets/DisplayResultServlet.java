package myservlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class DisplayResultServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Integer obj1=(Integer)req.getAttribute("fno");
		Integer obj2=(Integer)req.getAttribute("sno");
		Integer obj3=(Integer)req.getAttribute("sum");
		resp.setContentType("text/html");
		PrintWriter pw=resp.getWriter();
		pw.println("<p>Number are "+obj1+","+obj2+"</p>");
		pw.println("<p>Their sum is "+obj3+"</p>");
		pw.close();

	}
}
