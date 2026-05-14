<%@page import="com.tcs.servlet_simple_crud_operation.dao.UserDao"%>
<%@page import="com.tcs.servlet_simple_crud_operation.dto.User"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Display page</title>
</head>
<body>

<h4>display page</h4>

       <%
       List<User> users=new UserDao().getAllUserDao();
       %>
       
       <table border="2">
           <!--   row for heading -->
                 <tr>
                      <th>id</th>
                      <th>name</th>
                      <th>email</th>
                      <th>dob</th>
                      <th>gender</th>
                      <th colspan="2">action</th>
                 </tr>
                 
                 
               <!--   row for data -->
               <%for(User user:users) {%>
                 <tr>
                    <td><%=user.getId() %></td>
                    <td><%=user.getName() %></td>
                    <td><%=user.getEmail() %></td>
                    <td><%=user.getDob() %></td>
                    <td><%=user.getGender() %></td>
                    <td><a href="delete?id=<%=user.getId() %>"> delete</a></td>
                    <td> <a href="edit?id=<%=user.getId() %>">edit</a></td>
                    
                 </tr>
                 <%} %>
       </table>
        <!-- extra link -->
       <a href="register.jsp" style=" color:green;margin:3px;">register </a><br>
       <a href="edit.jsp" style=" color:green;margin:3px;">edit </a><br>
       <a href="login.jsp" style=" color:green;margin:3px;">login </a><br>
      
      
      
</body>
</html>