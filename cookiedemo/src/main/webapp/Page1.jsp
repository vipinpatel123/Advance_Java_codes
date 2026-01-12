<%@ page import="java.util.Date,java.text.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Page 1</title>
</head>
<body>
<%
Date today=new Date();
SimpleDateFormat sdf=new SimpleDateFormat("dd/MMM/yyyy@hh:mm:ss");
String str=sdf.format(today);
Cookie ck=new Cookie("lastvisit",str);
ck.setMaxAge(60*60);
response.addCookie(ck);
out.println("<p>Cookie send to the browser</p>");
out.println("<p>To view the cookie data visit  <a href='Page2.jsp'>Page2</a></p>");
%>
</body>
</html>