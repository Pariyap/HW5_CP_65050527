<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="model.Student" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
    </head>
    <body>
        <h2><%= request.getAttribute("successMessage") %></h2>
        <%
            Student rc = (Student) request.getAttribute("recentStudent"); 
        %>
        <h2><%= rc.getStudentId() %></h2>
        <h2><%= rc.getStudentName() %></h2>
        <h2><%= rc.getGpa() %></h2>

        <%
            Student s = (Student) request.getAttribute("newStudent");
            if (s != null) {
        %>
            <table border="1" cellpadding="5">
                <tr><th>ID</th><th>Name</th><th>GPA</th></tr>
                <tr>
                    <td><%= s.getStudentId() %></td>
                    <td><%= s.getStudentName() %></td>
                    <td><%= s.getGpa() %></td>
                </tr>
            </table>
        <%
            }
        %>

        <hr>
        <jsp:include page="list.jsp" />

        <br>
    </body>
</html>
