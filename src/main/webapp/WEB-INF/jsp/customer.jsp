<%
    if (session.getAttribute("email") == null ||
        !"customer".equals(session.getAttribute("role"))) {
        response.sendRedirect("login");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Customer Dashboard</title>
</head>
<body>

<h2>Customer Dashboard</h2>

<p>Welcome, Customer</p>

<p>Email: <%= session.getAttribute("email") %></p>

<a href="logout">Logout</a>

</body>
</html>
