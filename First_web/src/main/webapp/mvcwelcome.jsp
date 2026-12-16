<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<%@ page import="mvcDemo.*" %>

<!DOCTYPE html>
<html>
<head>
<title>Welcome Page</title>
</head>

<body>

Welcome, <%= session.getAttribute("username") %>

<br><br>

<jsp:useBean id="obj" class="mvcDemo.User"/>

<%
obj.setName((String)session.getAttribute("username"));
%>

Hello, <jsp:getProperty property="name" name="obj"/>

</body>
</html>