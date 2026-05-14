<%@page import="com.qsp.servlet_basic_crud_operation.dto.User"%>
<%@page import="java.util.List"%>
<%@page import="com.qsp.servlet_basic_crud_operation.dao.UserDao"%>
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
	UserDao dao = new UserDao();
	List<User> users = dao.getAllUserDao();
	String message=(String)request.getAttribute("msg");
	String message1=(String)request.getAttribute("msg1");
	%>

	<%if(message!=null){ %>
	   <h3 style="color: red"><%=message%></h3>
	<%}%>
	<%if(message1!=null){ %>
	   <h3 style="color: green;"><%=message1%></h3>
	<%}%>
	<div>
		<table border="2">
			<tr>
				<th>ID:</th>
				<th>NAME:</th>
				<th>EMAIL:</th>
				<th>GENDER:</th>
				<th>DOB:</th>
				<th colspan="2">ACTION</th>
			</tr>
			<%for(User user:users){ %>
			<tr>
				<td><%=user.getId()%></td>
				<td><%=user.getName()%></td>
				<td><%=user.getEmail()%></td>
				<td><%=user.getGender()%></td>
				<td><%=user.getDob()%></td>
				<td><a href="delete?id=<%=user.getId()%>">Delete</a></td>
				<td><a href="edit.jsp?id=<%=user.getId()%>"">EDIT</a></td>
			</tr>
			<%}%>
		</table>
	</div>
</body>
</html>