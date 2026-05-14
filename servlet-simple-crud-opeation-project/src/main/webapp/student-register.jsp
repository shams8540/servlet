<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>StudentRegisterPage</title>
</head>
<body>
		<form action="studentRegister" method="get">
		     <label>ID:</label><br>
		     <input type="number" placeholder="enter student id" name="id"><br>
		     <label>NAME:</label><br>
		     <input type="text" placeholder="enter student name" name="name"><br>
		     <label>EMAIL:</label><br>
		     <input type="email" placeholder="enter student email" name="email"><br>
		     <label>PHONE:</label><br>
		     <input type="tel" placeholder="enter student phone" name="phone"><br>
		     <label>PASSWORD:</label><br>
		     <input type="password" placeholder="enter student password" name="password"><br>
			 <label>GENDER:</label><br>
			 <input type="radio" name="gender" value="male">MALE
			 <input type="radio" name="gender" value="female">FEMALE
			 <input type="radio" name="gender" value="other">OTHER<br>
			 <input type="submit" value="register">
		</form>
</body>
</html>