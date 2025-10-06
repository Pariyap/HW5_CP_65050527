<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
    </head>
    <body>
        <p><%= request.getAttribute("errorMessage") %></p>

        <hr>
        <jsp:include page="list.jsp" />

        <br>
    </body>
</html>
