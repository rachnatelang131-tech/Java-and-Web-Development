<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Validation Page</title>
</head>
<body>

<%
String name = request.getParameter("Username");
String pass = request.getParameter("UserPass");

if(pass.equals("123")) {
    session.setAttribute("Uname", name);
%>
    <a href='loginwel.jsp'>Click to see Welcome Page</a>
<%
}
else {
%>
    <a href='loginerror.jsp'>Click to see Error Page</a>
<%
}
%>

</body>
</html>