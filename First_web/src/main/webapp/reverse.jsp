<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<h2>Reverse a String</h2>

<form method="post">

    Enter String:
    <input type="text" name="str">

    <input type="submit" value="Reverse">

</form>

<%
String s = request.getParameter("str");

if(s != null)
{
    String rev = "";

    for(int i = s.length()-1; i >= 0; i--)
    {
        rev = rev + s.charAt(i);
    }

    out.println("Reverse String = " + rev);
}
%>

</body>
</html>
