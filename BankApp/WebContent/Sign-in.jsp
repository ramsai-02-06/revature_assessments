<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>LOGIN</title>
</head>
<body>

<h2> enter the login email and password</h2>
<form action = LoginController >
			
			<label> Email: <input type = "email" placeholder="Email" name="email"> </label>
			<br><br>
			<label> Password: <input type = "password" placeholder="password" name="password"> </label>
			<br><br>
			<input type = "submit" value="submit">
		</form>
</body>
</html>