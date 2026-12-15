
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<%@page import="trial.User" %>

<jsp:useBean id="obj" class="trial.User"></jsp:useBean>

<jsp:setProperty property="id" name="obj" value="101"/>
<jsp:setProperty property="name" name="obj" value="Ashish"/>
<jsp:setProperty property="address" name="obj" value="Pune"/>
<jsp:setProperty property="email" name="obj" value="a@gmail.com"/>

id is- <jsp:getProperty property="id" name="obj"/> <br>

name is- <jsp:getProperty property="name" name="obj"/> <br>

address is- <jsp:getProperty property="address" name="obj"/> <br>

email is- <jsp:getProperty property="email" name="obj"/> <br>

</body>
</html>
