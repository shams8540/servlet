<%@page import="com.tcs.servlet_practice_project.dto.User"%>
<%@page import="com.tcs.servlet_practice_project.dao.UserDao"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
 
<h1>this is display page</h1>
<%

List<User> users=new UserDao().getAllUserDao();

%>
     <table border="2">
       <tr>
           <th>id</th>
           <th>name</th>
           <th>email</th>
           <th>dob</th>
           <th>gender</th>
           <th colspan="2">action</th>
       </tr>
     
     <!-- dynamic row for data -->
     <%for(User user:users) {%>
     <tr>
         <td><%=user.getId() %></td>
         <td><%=user.getName() %></td>
         <td><%=user.getEmail() %></td>
         <td><%=user.getDob() %></td>
         <td><%=user.getGender() %></td>
         <td><a href="delete?id=<%=user.getId() %>">delete</a></td>
          <td><a href="edit.jsp?id=<%=user.getId() %>">edit</a></td>
          
         
     </tr>
     <%} %>
     </table>
     
</body>
</html>