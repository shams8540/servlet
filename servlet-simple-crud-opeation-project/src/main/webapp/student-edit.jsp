<%@page import="com.jspider.servlet_simple_crud_opeation_project.entity.Student"%>
<%@page import="com.jspider.servlet_simple_crud_opeation_project.dao.StudentDao"%>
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
			int id = Integer.parseInt(request.getParameter("id"));
			Student student=new StudentDao().getStudentByIdDao(id);
		%>
		
		<form action="studentUpdate" method="post">
		     <input type="number" name="id" value="<%=student.getId()%>" hidden="true"><br>
		     <label>NAME:</label><br>
		     <input type="text" name="name" value="<%=student.getName()%>"><br>
		     <label>EMAIL:</label><br>
		     <input type="email" name="email" value="<%=student.getEmail()%>"><br>
		     <label>PHONE:</label><br>
		     <input type="tel" name="phone" value="<%=student.getPhone()%>"><br>
		     <label>PASSWORD:</label><br>
		     <input type="password"  name="password" value="<%=student.getPassword()%>"><br>
			 <label>GENDER:</label><br>
			 <input type="radio" name="gender" value="male" <%if(student.getGender().equalsIgnoreCase("male")){%>checked="checked"<%}%>>MALE
			 <input type="radio" name="gender" value="female" <%if(student.getGender().equalsIgnoreCase("female")){%>checked="checked"<%}%>>FEMALE
			 <input type="radio" name="gender" value="other" <%if(student.getGender().equalsIgnoreCase("other")){%>checked="checked"<%}%>>OTHER<br>
			 <input type="submit" value="UPDATE">
		</form>
</body>
</html>