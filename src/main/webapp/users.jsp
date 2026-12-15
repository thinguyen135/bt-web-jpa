<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP - User Admin</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Users</h1>

    <c:if test="${not empty message}">
        <p style="color: red;"><i><c:out value="${message}" /></i></p>
    </c:if>

    <c:choose>
        <c:when test="${empty users}">
            <p>No users found in the database.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th colspan="3">Email</th>
                </tr>
                <c:forEach var="user" items="${users}">
                    <c:url var="updateUrl" value="userAdmin">
                        <c:param name="action" value="display_user"/>
                        <c:param name="email" value="${user.email}"/>
                    </c:url>
                    <c:url var="deleteUrl" value="userAdmin">
                        <c:param name="action" value="delete_user"/>
                        <c:param name="email" value="${user.email}"/>
                    </c:url>
                    <tr>
                        <td><c:out value="${user.firstName}" /></td>
                        <td><c:out value="${user.lastName}" /></td>
                        <td><c:out value="${user.email}" /></td>
                        <td><a href="${updateUrl}">Update</a></td>
                        <td><a href="${deleteUrl}" onclick="return confirm('Delete this user?');">Delete</a></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <p>
        <a href="userAdmin">Refresh</a> |
        <a href="index.jsp">Add New User (Email List)</a>
    </p>
</body>
</html>
