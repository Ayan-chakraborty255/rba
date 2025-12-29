<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h2>Login</h2>

<form action="login" method="post">
    Email:
    <input type="text" name="email" required>
    <br><br>

    Password:
    <input type="password" name="password" required>
    <br><br>

    <input type="submit" value="Login">
</form>

<p style="color:red;">
    ${msg}
</p>

<p>
    New user?
    <a href="signup">Register here</a>
</p>

</body>
</html>
