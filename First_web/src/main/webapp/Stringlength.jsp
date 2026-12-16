<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>String Length</title>
</head>
<body>

<h2>Find String Length</h2>

<form method="post">

    Enter a String:
    <input type="text" name="str" required>

    <br><br>

    <input type="submit" value="Find Length">

</form>

<%!
    int findLength(String str)
    {
        return str.length();
    }
%>

<%
    String s = request.getParameter("str");

    if(s != null)
    {
        int length = findLength(s);
%>

<h3>Entered String: <%= s %></h3>

<h3>Length of String: <%= length %></h3>

<%
    }
%>

</body>
</html>