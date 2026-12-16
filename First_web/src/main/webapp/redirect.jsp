<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%@ page import="java.io.*" %>

<%
String role = request.getParameter("role");

if(role == null)
{
    role = "";
}

if(role.equals("admin"))
{
    response.sendRedirect("adminDashboard.jsp");
}
else if(role.equals("user"))
{
    response.sendRedirect("userDashboard.jsp");
}
else
{
    response.sendRedirect("accessDenied.jsp");
}
%>

</body>
</html>