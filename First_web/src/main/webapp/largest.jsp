<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>

<body>

<h2>Largest of Three Numbers</h2>

<form method="post">

    Enter First Number:
    <input type="number" name="a"><br><br>

    Enter Second Number:
    <input type="number" name="b"><br><br>

    Enter Third Number:
    <input type="number" name="c"><br><br>

    <input type="submit" value="Find Largest">

</form>

<%
String x = request.getParameter("a");
String y = request.getParameter("b");
String z = request.getParameter("c");

if(x != null && y != null && z != null)
{
    int a = Integer.parseInt(x);
    int b = Integer.parseInt(y);
    int c = Integer.parseInt(z);

    if(a >= b && a >= c)
        out.println("Largest = " + a);
    else if(b >= a && b >= c)
        out.println("Largest = " + b);
    else
        out.println("Largest = " + c);
}
%>

</body>
</html>
