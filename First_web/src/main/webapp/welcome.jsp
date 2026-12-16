<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<%
session.setAttribute("userRole", "admin");
session.setAttribute("loggedIn", true);

Boolean login = (Boolean)session.getAttribute("loggedIn");
String role = (String)session.getAttribute("userRole");

if(login != null && login)
{
    out.println("<h2>Welcome User!</h2>");

    if(role.equals("admin"))
    {
        out.println("You have admin privileges.");
    }
}
else
{
    out.println("Please Login First.");
}
%>



</body>
</html>