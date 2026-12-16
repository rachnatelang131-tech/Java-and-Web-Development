<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Square and Cube</title>
</head>
<body>

<h2>Calculate Square and Cube</h2>

<form method="post">

    Enter a Number:
    <input type="number" name="num" required>

    <br><br>

    <input type="submit" value="Calculate">

</form>

<%
    String n = request.getParameter("num");

    if(n != null)
    {
        int num = Integer.parseInt(n);

        int square = num * num;
        int cube = num * num * num;
%>

<h3>Number = <%= num %></h3>

<h3>Square = <%= square %></h3>

<h3>Cube = <%= cube %></h3>

<%
    }
%>

</body>
</html>