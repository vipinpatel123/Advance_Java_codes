<%@ page import="java.util.Date" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home page</title>
</head>
<body>
<%
Date visittime =new Date();
%>
<form action ="welcome.jsp">
Enter name:<input type="text" name="username"/> <br>
<input type ="hidden" value="<%=visittime %>" name="uservisit"/>
<button type="submit">click me</button>
</form>
</body>
</html>