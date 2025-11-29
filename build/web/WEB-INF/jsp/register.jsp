<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">

</head>
<body>

<div class="form-container">

    <h2>Create Account</h2>

    <form action="registerUser" method="POST">

        <label>Full Name</label>
        <input type="text" name="fullName" class="input-text" required>

        <label>Email</label>
        <input type="email" name="email" class="input-text" required>

        <label>Username</label>
        <input type="text" name="username" class="input-text" required>

        <label>Password</label>
        <input type="password" name="password" class="input-text" required>

        <label>Role</label>
        <select name="role" class="input-text">
            <option value="STUDENT">Student</option>
            <option value="FACULTY">Faculty</option>
        </select>

        <% if (request.getAttribute("error") != null) { %>
        <p class="error"><%=request.getAttribute("error")%></p>
        <% } %>

        <button type="submit" class="btn-primary">Register</button>
    </form>

</div>

</body>
</html>
