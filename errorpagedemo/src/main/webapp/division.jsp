<%@ page errorPage="showerror.jsp" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Division</title>
</head>
<body>
<%
String s1=request.getParameter("fno");
String s2=request.getParameter("sno");
int a=Integer.parseInt(s1);
int b=Integer.parseInt(s2);
int c=a/b;
out.println("Div is " +c);

%>
</body>
</html>