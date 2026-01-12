<%@ page import="java.util.*,in.scalive.bookapp.Pojo.*"  %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Show Books</title>
</head>
<body>
<%
String subject=(String)request.getAttribute("subject");
List<BookPojo> bookList=(ArrayList)request.getAttribute("bookList");
out.println("<h2>Books for subject "+subject+"</h2>");
out.println("<table border='2'>");
out.println("<tr><th>BookId</th><th>BookName</th><th>Subject</th><th>BookPrice</th></tr>");
for(BookPojo book:bookList){
	out.println("<tr><td>"+book.getBookId()+"</td><td>"+book.getBookName()+"</td><td>"+book.getSubject()+"</td><td>"+book.getPrice()+"</td></tr>");
}
out.println("</table>");
%>
</body>
</html>