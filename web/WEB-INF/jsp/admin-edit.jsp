<%@ page import="com.library.model.Book" %>
<%@ include file="menu.jsp" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Edit Book</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<nav class="navbar navbar-dark bg-dark">
    <a class="navbar-brand ms-3" href="#">Library System</a>
</nav>

<div class="container mt-4">

    <h2>Edit Book</h2>

    <form method="post" action="${pageContext.request.contextPath}/updateBook">

        <input type="hidden" name="id" value="${book.id}">

        <div class="mb-3">
            <label>Title:</label>
            <input type="text" class="form-control" name="title" value="${book.title}" required>
        </div>

        <div class="mb-3">
            <label>Author:</label>
            <input type="text" class="form-control" name="author" value="${book.author}" required>
        </div>

        <div class="mb-3">
            <label>ISBN:</label>
            <input type="text" class="form-control" name="isbn" value="${book.isbn}" required>
        </div>

        <div class="mb-3">
            <label>Quantity:</label>
            <input type="number" class="form-control" name="quantity" value="${book.quantity}" required>
        </div>

        <button type="submit" class="btn btn-success">Update</button>
        <a href="${pageContext.request.contextPath}/admin" class="btn btn-secondary">Cancel</a>

    </form>

</div>
</body>
</html>
