<%@ page import="java.util.*, com.library.model.Borrow" %>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Borrowed Books</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

    <style>
        .returned-label {
            padding: 4px 8px;
            background: #28a745;
            color: white;
            border-radius: 4px;
            font-size: 12px;
        }
        .btn-return {
            padding: 4px 10px;
            background: #dc3545;
            color: white;
            border-radius: 4px;
            text-decoration: none;
        }
        .btn-return:hover {
            background: #b52a37;
        }
    </style>
</head>

<body>

<div class="container mt-4">

    <h2 class="mb-4">My Borrow History</h2>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Book Title</th>
            <th>Author</th>
            <th>ISBN</th>
            <th>Issued On</th>
            <th>Returned On</th>
            <th>Action</th>
        </tr>
        </thead>

        <tbody>

        <%
            List<Borrow> list = (List<Borrow>) request.getAttribute("history");
            for (Borrow b : list) {
        %>

        <tr>
            <td><%= b.getId() %></td>
            <td><%= b.getBookTitle() %></td>
            <td><%= b.getBookAuthor() %></td>
            <td><%= b.getBookIsbn() %></td>
            <td><%= b.getIssueDate() %></td>

            <td>
                <%= (b.getReturnDate() == null) ? "Not Returned" : b.getReturnDate() %>
            </td>

            <td>
                <% if (b.getReturnDate() == null) { %>

                    <a class="btn-return"
                       href="returnBook?borrowId=<%= b.getId() %>&bookId=<%= b.getBookId() %>&userId=<%= b.getUserId() %>">
                        Return
                    </a>

                <% } else { %>

                    <span class="returned-label">Returned</span>

                <% } %>
            </td>

        </tr>

        <% } %>

        </tbody>
    </table>

</div>

</body>
</html>
