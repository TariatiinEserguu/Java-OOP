<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Admin Login</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
    <h1>Admin Login</h1>

    <c:forEach var="error" items="${errors}">
        <p class="error"><c:out value="${error}" /></p>
    </c:forEach>

    <form action="<c:url value='/login' />" method="post">
        <label>Name
            <input type="text" name="name" value="<c:out value='${name}' />" autocomplete="username">
        </label>
        <label>Password
            <input type="password" name="password" autocomplete="current-password">
        </label>
        <button type="submit">Login</button>
    </form>

    <p><a href="<c:url value='/shop' />">Back to Shop</a></p>
</body>
</html>
