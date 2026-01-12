<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
.p1{
  color: green;
}
</style>
</head>
<body>
<%
String str1=request.getParameter("fno");
String str2=request.getParameter("sno");
try{
	int a=Integer.parseInt(str1);
	int b=Integer.parseInt(str2);
	int c=a+b;
	out.println("<p> Nos are "+a+","+b+"</p>");
	out.println("<p>Their sum is "+c+"</p>");
}catch(NumberFormatException ex) {
	out.println("<p>Please enter number only</p>");
	}
%>
</body>
</html>