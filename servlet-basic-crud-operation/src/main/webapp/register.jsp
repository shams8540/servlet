<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Regsiter-Page</title>
</head>
<body>
	<form action="userRegister" method="get">
		<label>UserId:</label><br>
		<input type="number" placeholder="enter user id" name="userid"><br>
		<label>UserName:</label><br>
		<input type="text" placeholder="enter user name" name="username"><br>
		<label>UserEmail:</label><br>
		<input type="email" placeholder="enter user email" name="useremail"><br>
		<label>UserDob:</label><br>
		<input type="date"  name="userdob"><br>
		<label>UserGender:</label><br>
		<input type="radio"  name="gender" value="male">Male &nbsp;
		<input type="radio"  name="gender" value="female">female &nbsp;
		<input type="radio"  name="gender" value="other">other<br>
		<input type="submit" value="register">
	</form>
</body>
</html>