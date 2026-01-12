<%@ page session="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logged In</title>
</head>
<body>
<%
  String username=request.getParameter("username");
  String password=request.getParameter("password");
  if(username.equals("vipin") && password.equals("admin")){
	  HttpSession session=request.getSession();
	  session.setAttribute("username",username);
	  out.println("<p>Welcome <b>"+username+"</b>");
	  out.println("<a href='members.jsp'>You can visit members page</a>");
  }else{
	  out.println("<p>Invalid username/password</p>");
	  out.println("<a href='login.html'>Try again</a>");
  }
%>
</body>
</html>