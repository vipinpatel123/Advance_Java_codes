<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String username=request.getParameter("username");
String uservisit =request.getParameter("uservisit");
%>
<p>Welcome dear <%=username %></p>
<p>You opened the home page at <%= uservisit %></p>
</body>
</html>