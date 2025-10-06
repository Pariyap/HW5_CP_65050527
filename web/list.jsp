<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Student" %>
<%
    List<Student> students = (List<Student>) request.getAttribute("students");
%>
<table border="1" cellpadding="5">
    <tr>
        <th>Student ID</th>
        <th>Student Name</th>
        <th>GPA</th>
    </tr>
    <%
        if (students != null && !students.isEmpty()) {
            for (Student stu : students) {
    %>
    <tr>
        <td><%= stu.getStudentId() %></td>
        <td><%= stu.getStudentName() %></td>
        <td><%= stu.getGpa() %></td>
    </tr>
    <%
            }
        } else {
    %>
    <tr>
    </tr>
    <%
        }
    %>
</table>
