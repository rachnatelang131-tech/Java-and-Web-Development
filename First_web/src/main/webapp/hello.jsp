<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hello World</title>
</head>
<body>

<h2>using JSP Scriptlet tag</h2>
<% out.println("Hello World!!!");
%>

<h2>using JSP Expression tag</h2>
<%= "Hello World!" %>

<h2>using JSP Declaration tag</h2>
<%!
    String message = "Hello, World!";
%>
<%= message %>

</body>
</html>