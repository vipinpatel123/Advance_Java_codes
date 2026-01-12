<%@ page session="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Members Page</title>
</head>
<body>
<%
   HttpSession session=request.getSession(false);
   if(session==null){
	   out.println("<p>Sorry! This is a private page</p>");
	   out.println("<p>It can obkly be accessed after login</p>");
	   out.println("Please <a href='login.html'>Login</a>");
   }else{
	   String name=(String)session.getAttribute("username");
	   out.println("<p>Hey  "+name+", Welcome to members area</p>");
	   out.println("<p>You will get special benefits as a premium member</p>");
	   
   }

%>
</body>
</html>