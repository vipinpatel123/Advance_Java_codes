package in.scalive.bookapp.Controller;

import java.io.IOException;
import java.util.List;

import in.scalive.bookapp.Dao.BookDao;
import in.scalive.bookapp.Pojo.BookPojo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BookControllerServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException,IOException {
		String subject=request.getParameter("subject");
		if(subject.isEmpty()) {
			response.sendRedirect("showerror.html");
			return;
		}
		try {
			List<BookPojo>bookList=BookDao.getBooksBySubject(subject);
			if(bookList.isEmpty()) {
				RequestDispatcher rd=request.getRequestDispatcher("nobooks.jsp");
				request.setAttribute("subject", subject);
				rd.forward(request, response);
			}else {
				RequestDispatcher rd=request.getRequestDispatcher("showbooks.jsp");
				request.setAttribute("subject", subject);
				request.setAttribute("bookList", bookList);
				rd.forward(request, response);
			}
		}catch(Exception ex) {
			response.sendRedirect("showerror.html"); 
		}
	}

}
