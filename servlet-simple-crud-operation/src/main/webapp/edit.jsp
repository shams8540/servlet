<%@page import="com.tcs.servlet_simple_crud_operation.dao.UserDao"%>
<%@page import="com.tcs.servlet_simple_crud_operation.dto.User"%>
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
  int id=Integer.parseInt(request.getParameter("userId"));
      User user=new UserDao().getUserByIdDao(id);

%>
  <h1>edit form</h1>
<div>
  <form action="userUpdate" method="get">
      <label>user-id</label><br>
      <input type="number"  name="userId" value="<%= user.getId()%>"><br>
      <label>user name</label><br>
      <input type="text"  name="userName"value="<%= user.getName()%>"><br>
       <label>user-email</label><br>
      <input type="email"  name="userEmail"value="<%= user.getEmail()%>"><br>
      <label>user dob</label><br>
      <input type="date"  name="userDob"value="<%= user.getDob()%>"><br>
       <label>user-password</label><br>
      <input type="password"  name="userPassword"value="<%= user.getPassword()%>"><br>
       <label>user gender</label><br>
      <input type="radio" name="gender" value="male" <%if(user.getGender().equalsIgnoreCase("male")){ %>checked="checked"<%} %>>male
      <input type="radio" name="gender"value="female"<%if(user.getGender().equalsIgnoreCase("female")){ %>checked="checked"<%} %>>female<br>
      
      <input type="submit" value="update">
     
     <!-- extra link -->
      <a href="display.jsp" style=" color:green;margin:3px;">display </a><br>
       <a href="register.jsp" style=" color:green;margin:3px;">register </a><br>
       <a href="login.jsp" style=" color:green;margin:3px;">login </a><br>
      
      
      
      
     
   
  </form>
</div>
</body>
</html>