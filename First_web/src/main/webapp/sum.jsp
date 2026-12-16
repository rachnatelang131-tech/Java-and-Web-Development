<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sum Of Two Numbers</title>
</head>
<body>

<h2>Sum of Two Numbers</h2>

<form method ="post">
Enter the first number:
<input type = "number" name="n1" required>
<br><br>
Enter the second number:
<input type = "number" name="n2" required>
<br><br>

<br><br>
<input type="submit" value="ADD / SUM">

</form>

<%
    String a = request.getParameter("n1");
    String b = request.getParameter("n2");

    if(a != null && b != null)
    {
        int num1 = Integer.parseInt(a);
        int num2 = Integer.parseInt(b);

        int sum = num1 + num2;
%>

<h3>Sum = <%= sum %></h3>
<% 
         }
%>

</body>
</html>