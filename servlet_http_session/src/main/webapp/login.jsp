<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>login page</title>
</head>
<body>
    <h1>this is login form</h1>
    <%
    String msg=(String)request.getAttribute("msg");
    if(msg!=null){
    %>
           <h4 style="color:red"> <%=msg %></h4>
    <%} %>
    <form action="loginUser" method="post">
         <lable>user email</lable>
        <input type="email" placeholder="emter email" name="email"><br>
        <lable>user password</lable>
        <input type="password" placeholder="emter password" name="password"><br>
        <input type="submit" value="login">
        
    
    </form>
    
    
    
</body>
</html>