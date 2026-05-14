<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>INDEX-PAGE</title>
</head>
<body>
	<h3>This is My First Page With Servlet API</h3>

	<%
	int a = 10;

	out.print(a);

	for (int i = 0; i <= 10; i++) {
	%>

	<h3 style="color: red;">
		<%
		out.print(i);
		%>
	</h3>

	<h5><%=i%></h5>

	<%
	}
	%>

	<%!public int addTwoNumber(int a, int b) {

		return a + b;
	}%>
	
	<% int sum=addTwoNumber(23, 23); %>
	
	<p><%=sum%></p>
</body>
</html>