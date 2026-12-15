<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP - Update User</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Update User</h1>
    <p>NOTE: You can't update the email address.</p>

    <c:if test="${not empty message}">
        <p style="color: red;"><i><c:out value="${message}" /></i></p>
    </c:if>

    <form action="userAdmin" method="post">
        <input type="hidden" name="action" value="update_user">
        <input type="hidden" name="email" value="<c:out value='${user.email}'/>">

        <label>Email:</label>
        <input type="email" value="<c:out value='${user.email}'/>" disabled><br>

        <label>First Name:</label>
        <input type="text" name="firstName" value="<c:out value='${user.firstName}'/>" required><br>

        <label>Last Name:</label>
        <input type="text" name="lastName" value="<c:out value='${user.lastName}'/>" required><br>

        <label>&nbsp;</label>
        <input type="submit" value="Update" id="submit">
    </form>

    <p><a href="userAdmin">Back to User List</a></p>
</body>
</html>
