<%@page import="com.qsp.servlet_basic_crud_operation.dao.UserDao"%>
<%@page import="com.qsp.servlet_basic_crud_operation.dto.User"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit-Page</title>
</head>
<body>
	<h3>Edit-User-Details</h3>
	
	<%
		int id=Integer.parseInt(request.getParameter("id"));
		User user=new UserDao().getUserByIdDao(id);
	%>
	
	
	<form action="userUpdate" method="post">
		<label>UserId:</label><br>
		<input type="number" name="userid" value="<%=user.getId()%>"><br>
		<label>UserName:</label><br>
		<input type="text" name="username" value="<%=user.getName()%>"><br>
		<label>UserEmail:</label><br>
		<input type="email"  name="useremail" value="<%=user.getEmail()%>"><br>
		<label>UserDob:</label><br>
		<input type="date"  name="userdob" value="<%=user.getDob()%>"><br>
		<label>UserGender:</label><br>
		<input type="radio"  name="gender" value="male" <%if(user.getGender().equalsIgnoreCase("male")){%>checked="checked"<%}%>>Male &nbsp;
		<input type="radio"  name="gender" value="female" <%if(user.getGender().equalsIgnoreCase("female")){%>checked="checked"<%}%>>female &nbsp;
		<input type="radio"  name="gender" value="other" <%if(user.getGender().equalsIgnoreCase("other")){%>checked="checked"<%}%>>other<br>
		<input type="submit" value="update">
	</form>
</body>
</html>