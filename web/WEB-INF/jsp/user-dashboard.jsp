<%@ page import="java.util.*, com.library.model.Book" %>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<div class="container">
    <h2>Available Books</h2>

    <table class="styled-table">
        <thead>
        <tr>
            <th>Title</th>
            <th>Author</th>
            <th>ISBN</th>
            <th>Quantity</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>

        <%
            List<Book> books = (List<Book>) request.getAttribute("books");
            for (Book b : books) {
        %>

        <tr>
            <td><%= b.getTitle() %></td>
            <td><%= b.getAuthor() %></td>
            <td><%= b.getIsbn() %></td>
            <td><%= b.getQuantity() %></td>

            <td>
                <% if (b.getQuantity() > 0) { %>
                    <a class="btn-small" href="issueBook?bookId=<%= b.getId() %>">Issue</a>
                <% } else { %>
                    <button class="btn-disabled">Out of Stock</button>
                <% } %>
            </td>
        </tr>

        <% } %>

        </tbody>
    </table>

</div>

</body>
</html>
