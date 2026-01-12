<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome Page</title>
</head>
<body>
<p> Welcome <%= request.getParameter("username") %> to the home page</p>
<%@ include file="showdate.jsp" %>
</body>
</html>