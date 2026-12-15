<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Murach's Java Servlets and JSP</title>
        <link rel="stylesheet" href="styles/main.css" type="text/css"/>
    </head>
    <body>
        <h1>Join our email list</h1>
        <p>To join our email list, enter your name and email address below.</p>
        <c:if test="${not empty message}">
            <p style="color: red;"><i><c:out value="${message}" /></i></p>
        </c:if>
        <form action="emailList" method="post">
            <input type="hidden" name="action" value="add">
            <label>Email:</label>
            <input type="email" name="email" value="<c:out value='${user.email}'/>" required><br>

            <label>First name:</label>
            <input type="text" name="firstName" value="<c:out value='${user.firstName}'/>" required><br>

            <label>Last name:</label>
            <input type="text" name="lastName" value="<c:out value='${user.lastName}'/>" required><br>

            <label>&nbsp;</label>
            <input type="submit" value="Join Now" id="submit">
        </form>
        <p><a href="userAdmin">View / Manage Users (User Admin)</a></p>
    </body>
</html>
