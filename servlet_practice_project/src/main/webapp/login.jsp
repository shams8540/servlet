<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
String message=(String)request.getAttribute("msg");
if(message!=null){
%>

<h4 style="color:red"><%=message %></h4>

<%} %>
      <form action="login" method="get">
      <lable>email</lable>
      <input type="email" name="userEmail" ><br>
      <lable>password</lable>
      <input type="password" name="userPassword"><br>
      <input type="submit" value="login">
      
      </form>
</body>
</html>