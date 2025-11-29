<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">

</head>
<body>

<div class="form-container">
    <h2>Login</h2>

    <form action="loginUser" method="POST">

        <label>Username</label>
        <input type="text" name="username" class="input-text" required>

        <label>Password</label>
        <input type="password" name="password" class="input-text" required>

        <% if (request.getAttribute("error") != null) { %>
        <p class="error"><%=request.getAttribute("error")%></p>
        <% } %>

        <button type="submit" class="btn-primary">Login</button>
    </form>

    <p>New user? <a href="register" class="link">Register here</a></p>
</div>

</body>
</html>
