<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Balance</title>
</head>
<body>
		<form action = "BalanceController" >
		<input type = "submit" value="Balance">
		</form>
		<br><br>
		
		<h2>Welcome</h2>

		<h3>Your Current Balance:</h3>

		<h1 style="color:green;"> ${balance}</h1>
</body>
</html>