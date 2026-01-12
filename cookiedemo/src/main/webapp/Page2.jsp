<%@ page  language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Page 2</title>
</head>
<body>
<%
Cookie []all=request.getCookies();
if(all!=null){
	for(Cookie c:all){
		if(c.getName().equals("lastvisit")){
		out.println("Cookie value is"+c.getValue());
		break;
		}
	}
}else{
	out.println("No cookies found!");
}

%>
</body>
</html>