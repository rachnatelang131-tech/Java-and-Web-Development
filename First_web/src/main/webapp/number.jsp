<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Check Number<title>
</head>
<body>

<h2>Check Number</h2>

<form method="post">
    Enter Number:
    <input type="number" name="num">
    <input type="submit" value="Check">
</form>

<%
String s = request.getParameter("num");

if(s != null)
{
    int n = Integer.parseInt(s);

    if(n > 0)
        out.println("Positive Number");
    else if(n < 0)
        out.println("Negative Number");
    else
        out.println("Zero");
}
%>

</body>
</html>