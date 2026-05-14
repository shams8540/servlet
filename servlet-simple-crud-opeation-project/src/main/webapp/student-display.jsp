<%@page
	import="com.jspider.servlet_simple_crud_opeation_project.entity.Student"%>
<%@page import="java.util.List"%>
<%@page
	import="com.jspider.servlet_simple_crud_opeation_project.dao.StudentDao"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Display-Page</title>
</head>
<body>
	<h4>student display page</h4>
	<%
	List<Student> students = new StudentDao().getAllStudentDao();
	%>

	<table border="2">
		<tr>
			<th>ID:</th>
			<th>NAME:</th>
			<th>EMAIL:</th>
			<th>PHONE:</th>
			<th>GENDER:</th>
			<th colspan="2">ACTION:</th>
		</tr>
		<%for(Student student:students){ %>
		<tr>
			<td><%=student.getId()%></td>
			<td><%=student.getName()%></td>
			<td><%=student.getEmail()%></td>
			<td><%=student.getPhone()%></td>
			<td><%=student.getGender()%></td>
			<td><a href="deleteStudent?id=<%=student.getId()%>">DELETE</a></td>
			<td><a href="student-edit.jsp?id=<%=student.getId()%>">EDIT</a></td>
		</tr>
		<%}%>
	</table>


</body>
</html>