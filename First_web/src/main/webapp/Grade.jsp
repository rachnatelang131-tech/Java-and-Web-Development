<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Grade Calculator</title>
</head>
<body>

<h2>Grade Calculator</h2>

<form method="post">

    Enter Marks:
    <input type="number" name="marks" min="0" max="100" required>

    <br><br>

    <input type="submit" value="Find Grade">

</form>

<%
    String m = request.getParameter("marks");

    if(m != null)
    {
        int marks = Integer.parseInt(m);

        if(marks >= 0 && marks <= 100)
        {
            int grade = marks / 10;

            switch(grade)
            {
                case 10:
                case 9:
                    out.println("<h3>Grade A</h3>");
                    break;

                case 8:
                    out.println("<h3>Grade B</h3>");
                    break;

                case 7:
                    out.println("<h3>Grade C</h3>");
                    break;

                case 6:
                    out.println("<h3>Grade D</h3>");
                    break;

                case 5:
                    out.println("<h3>Grade E</h3>");
                    break;

                default:
                    out.println("<h3>Grade F (Fail)</h3>");
            }
        }
        else
        {
            out.println("<h3>Please enter marks between 0 and 100.</h3>");
        }
    }
%>

</body>
</html>