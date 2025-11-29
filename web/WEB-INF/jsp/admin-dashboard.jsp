<%@ page import="java.util.*, com.library.model.Book" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Librarian Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <a class="navbar-brand ms-3" href="#">Library System</a>
    <div class="ms-auto me-4">
        <a href="${pageContext.request.contextPath}/" class="btn btn-outline-light btn-sm">Home</a>
        <a href="${pageContext.request.contextPath}/admin" class="btn btn-outline-light btn-sm">Admin Dashboard</a>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<div class="container mt-4">

    <h2>Librarian Dashboard</h2>

    <a href="${pageContext.request.contextPath}/addBookForm"
       class="btn btn-primary mb-3">Add New Book</a>

    <table class="table table-bordered table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Author</th>
            <th>ISBN</th>
            <th>Quantity</th>
            <th>Available</th>
            <th>Actions</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="book" items="${books}">
            <tr>
                <td>${book.id}</td>
                <td>${book.title}</td>
                <td>${book.author}</td>
                <td>${book.isbn}</td>
                <td>${book.quantity}</td>

                <td>
                    <c:choose>
                        <c:when test="${book.available}">
                            <span class="badge bg-success">Available</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge bg-danger">Out of Stock</span>
                        </c:otherwise>
                    </c:choose>
                </td>

                <td>
                    <a href="${pageContext.request.contextPath}/editBookForm?id=${book.id}"
                       class="btn btn-success btn-sm">Edit</a>

                    <a href="${pageContext.request.contextPath}/deleteBook?id=${book.id}"
                       class="btn btn-danger btn-sm"
                       onclick="return confirm('Are you sure you want to delete this book?')">
                        Delete
                    </a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

</div>
</body>
</html>
