<%
    if (session.getAttribute("email") == null ||
        !"admin".equals(session.getAttribute("role"))) {
        response.sendRedirect("login");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
</head>
<body>

<h2>Admin Dashboard</h2>

<p>Welcome, Admin</p>

<p>Email: <%= session.getAttribute("email") %></p>

<a href="logout">Logout</a>

</body>
</html>
