<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>list of languages</title>
</head>
<body>
<h2>list of programming languages</h2>
<% 
String languages[] = {"java", "python", "c++" };
out.println("<ul>");

for(int i = 0;i < languages.length;i++)
{
    out.println("<li>" + languages[i] + "</li>");
}

out.println("</ul>");
%>

</body>
</html>