package myservlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class MyFirstServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
		response.setContentType("text/html");
        PrintWriter pw=response.getWriter();
        pw.println("<html>");
        pw.println("<head>");
        pw.println("<title>My First Servlet</title>");
        pw.println("<style>h2{color:red;}</style>");
        pw.println("</head>");
        pw.println("<body>");
        pw.println("<h2>Welcome To The World Of Java Backend!</h2>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();
	}

}
