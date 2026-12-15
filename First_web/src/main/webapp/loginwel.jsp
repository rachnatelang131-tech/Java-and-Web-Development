<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<title>Welcome Page</title>
</head>
<body>

<h2>Welcome <%= session.getAttribute("Uname") %></h2>

</body>
</html>