<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>SIGN UP</title>
</head>
<body>
		<h2>New User</h2>
		<br>
		<h4>Registration page</h4>
		<br>
		<form action = RegisterController >
			<label> ID: <input type = "text" placeholder="Id" name="ID" required> </label>
			<br><br>
			<label> First Name: <input type = "text" placeholder="firstname" name="fname"> </label>
			<br><br>
			<label> Last Name: <input type = "text" placeholder="Lastname" name="lname"> </label>
			<br><br>
			<label> Mob: <input type = "number" placeholder="Mob" name="mob"> </label>
			<br><br>
			<label> Email: <input type = "email" placeholder="Email" name="email"> </label>
			<br><br>
			<label> Password: <input type = "password" placeholder="password" name="password"> </label>
			<br><br>
			<label> Address: <input type = "text" placeholder="address" name="address"> </label>
			<br><br>
			<label> Balance: <input type = "number" placeholder="amount" name="balance"> </label>
			<br><br>
			<input type = "submit" value="submit">
		</form>
</body>
</html>