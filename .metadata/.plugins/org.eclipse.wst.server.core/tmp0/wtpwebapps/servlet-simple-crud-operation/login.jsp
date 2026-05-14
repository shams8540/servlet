<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>LogIn page</title>
</head>
<body>
<%
String message=(String)request.getAttribute("msg");
if(message!=null){
%>

<h4 style="color:red"><%=message %></h4>

<%} %>
<form action="loginUser" method="get">
<lable> user Email</lable><br>
<input type="email" placeholder="enter your email" name="userEmial"></input>
<lable> user Password</lable><br>
<input type="password" placeholder="enter your password" name="password"></input>
<input type="submit" value="login"></input><br>


 <!-- extra link -->
      <a href="display.jsp" style=" color:green;margin:3px;">display </a><br>
       <a href="register.jsp" style=" color:green;margin:3px;">register </a><br>
       <a href="edit.jsp" style=" color:green;margin:3px;">edit </a><br>
      
</form>
</body>
</html>