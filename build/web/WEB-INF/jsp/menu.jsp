<div class="navbar">
    <h2>Library System</h2>
    <div>
        <a href="${pageContext.request.contextPath}/index">Home</a>

        <% 
            com.library.model.User u = 
               (com.library.model.User) session.getAttribute("currentUser"); 
               
            if (u != null) {

                if (u.getRole().equalsIgnoreCase("LIBRARIAN")) {
        %>
                    <a href="${pageContext.request.contextPath}/admin">Admin Dashboard</a>

        <% 
                } else { 
        %>
                    <a href="${pageContext.request.contextPath}/user">User Dashboard</a>
                    <a href="${pageContext.request.contextPath}/myBorrowedBooks">My Borrowed Books</a>
        <%
                } // end user role check
        %>

            <a href="${pageContext.request.contextPath}/logout">Logout</a>

        <% 
            } else { // Not logged in 
        %>
            <a href="${pageContext.request.contextPath}/login">Login</a>
            <a href="${pageContext.request.contextPath}/register">Register</a>
        <% } %>
    </div>
</div>
