<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Shop</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body class="customer">
    <h1>Shop</h1>

    <c:if test="${empty productList}">
        <p>There are no products.</p>
    </c:if>
    <c:if test="${not empty productList}">
        <table>
            <thead>
                <tr><th scope="col">Name</th><th scope="col">Category</th><th scope="col">Price</th></tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${productList}">
                    <tr>
                        <td><c:out value="${product.name}" /></td>
                        <td><c:out value="${product.categoryName}" /></td>
                        <td>${product.price}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <p><a href="<c:url value='/login' />">Admin Login</a></p>
</body>
</html>
