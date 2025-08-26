<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>
<body>
<center>
<%
request.getAttribute("message");

%>
<form action = "login" method = "get">
<h2>Login Page</h2>
<label for = "message" style="color: red;">${message}</label><br><br>
<label for ="email">Enter registered email</label>
<input type = "email" name = "email" required><br><br>
<label for = "password">Enter Password</label>
<input type = "password" name = "password" required><br><br>
<button>login</button>

</center>
</form>
</body>
</html>