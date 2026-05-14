<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>register user</title>
</head>
<body>
  <h2>registration form</h2>
  <div>
  <form action="userRegister" method="post"> //get or post both work
      <label>user-id</label><br>
      <input type="number" placeholder="enter user id" name="userId"><br>
      <label>user name</label><br>
      <input type="text" placeholder="enter user name" name="userName"><br>
       <label>user-email</label><br>
      <input type="email" placeholder="enter user email" name="userEmail"><br>
      <label>user dob</label><br>
      <input type="date"  name="userDob"><br>
       <label>user-password</label><br>
      <input type="password" placeholder="enter user password" name="userPassword"><br>
       <label>user gender</label><br>
      <input type="radio" name="gender" value="male">male
      <input type="radio" name="gender"value="female">female<br>
      
      <input type="submit" value="register"><br>
     
     <!-- extra link -->
      <a href="display.jsp" style=" color:green;margin:3px;">display </a><br>
       <a href="login.jsp" style=" color:green;margin:3px;">login </a><br>
       <a href="edit.jsp" style=" color:green;margin:3px;">edit </a><br>
      
      
      
      
     
   
  </form>
</div>
</body>
</html>