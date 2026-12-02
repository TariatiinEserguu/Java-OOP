<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Admin Menu</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
    <h1>Admin Menu</h1>
    <ul>
        <li><a href="<c:url value='/products' />">Product List</a></li>
        <li><a href="<c:url value='/productAdd' />">Add Product</a></li>
    </ul>
    <p><a href="<c:url value='/shop' />">Logout</a></p>
</body>
</html>
