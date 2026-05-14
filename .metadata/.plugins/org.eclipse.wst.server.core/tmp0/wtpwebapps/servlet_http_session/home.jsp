<%@page import="jakarta.servlet.http.HttpSession"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>home page</title>
</head>
<body>

      <%
      HttpSession httpSession=request.getSession();
        String email=(String)httpSession.getAttribute("userEmail");
            
        if(email!=null){
      %>
      <h3>welcome to home page</h3>
      
      
      <a href="about.jsp">about us</a>
      <a href="contact.jsp">contact us</a>
    <%}else{ %>
    
    <%
    request.setAttribute("msg","your session is expired");
    request.getRequestDispatcher("login.jsp").forward(request,response);
    
    %>
    
    <%} %>

      

</body>
</html>