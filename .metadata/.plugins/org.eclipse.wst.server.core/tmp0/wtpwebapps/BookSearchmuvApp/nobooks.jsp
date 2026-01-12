<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>No Books</title>
</head>
<body>
<p>Sorry !, no books of the subject<%= request.getAttribute("subject") %> found in our DB</p>
</body>
</html>