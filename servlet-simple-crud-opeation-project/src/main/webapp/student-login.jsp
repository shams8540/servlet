<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>LOGIN-PAGE</title>
</head>
<body>
		<%
		String message=(String)request.getAttribute("msg");
		if(message!=null){
		%>
			<h5 style="color: green"><%= message%></h5>
		<%}%>
		<h4>Welcome to Login Page</h4>
		
		<form action="studentLogin" method="get">
		
		     <label>USERNAME:</label><br>
		     <input type="email" placeholder="enter your email" name="email"><br>
		    
		     <label>PASSWORD:</label><br>
		     <input type="password" placeholder="enter your password" name="password"><br>
			
			 <input type="submit" value="LOGIN">
		</form>
</body>
</html>