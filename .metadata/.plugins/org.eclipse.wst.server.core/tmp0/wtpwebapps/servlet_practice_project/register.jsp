<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
      <h1>this is practice page</h1>
      <form action="userform" method="get">
      <label>user-id</label><br>
      <input type="number" placeholder="enter user id" name="userId"><br>
      <label>user name</label><br>
      <input type="text" placeholder="enter user name" name="userName"><br>
       <label>user-email</label><br>
      <input type="email" placeholder="enter user email" name="userEmail"><br>
       <label>user-password</label><br>
      <input type="password" placeholder="enter user password" name="userPassword"><br>
      <label>user dob</label><br>
      <input type="date"  name="userDob"><br>
       <label>user gender</label><br>
      <input type="radio" name="gender" value="male">male
      <input type="radio" name="gender"value="female">female<br>
      
      <input type="submit" value="register">
     
      </form>
</body>
</html>