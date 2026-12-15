<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Forward Page</title>
</head>
<body>

<%
String n = request.getParameter("uname");
String age = request.getParameter("uage");
String school = request.getParameter("uschool");
%>

<jsp:forward page="Acfwd2.jsp">

<jsp:param value="<%=n%>" name="studname"/>
<jsp:param value="<%=age%>" name="studage"/>
<jsp:param value="<%=school%>" name="studschool"/>

</jsp:forward>

</body>
</html>