package myservlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class AddNosServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter pw=resp.getWriter();
		String firstNum=req.getParameter("fno");
		String secNum=req.getParameter("sno");
		RequestDispatcher rd=null;
		try {
			int a=Integer.parseInt(firstNum);
			int b=Integer.parseInt(secNum);
			int c=a+b;
			req.setAttribute("fno", a);
			req.setAttribute("sno", b);
			req.setAttribute("sum", c);
			rd=req.getRequestDispatcher("DisplayResultServlet");
			rd.forward(req, resp);
		}catch(NumberFormatException ex) {
			rd=req.getRequestDispatcher("home.html");
			rd.include(req, resp);
			pw.println("<p style='color:crimson;'>Please input digits only</P>");
			pw.close();
		}
	}
}
