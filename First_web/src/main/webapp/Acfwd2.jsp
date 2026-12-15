<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Details</title>
</head>
<body>

<h2>Student Details</h2>

<%
String name = request.getParameter("studname");
String age = request.getParameter("studage");
String school = request.getParameter("studschool");
%>

Name: <%=name%> <br><br>

Age: <%=age%> <br><br>

School: <%=school%>

</body>
</html>