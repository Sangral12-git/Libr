<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Home</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<div class="navbar">
    <h2>Library Management System</h2>
    <div>
        <a href="login">Login</a>
        <a href="register">Register</a>
    </div>
</div>

<div class="container">
    <h1>Welcome to the Library</h1>
    <p>Manage, borrow and explore books easily using the system.</p>

    <br><br>

    <a href="login" class="btn-primary">Get Started</a>
</div>

</body>
</html>
