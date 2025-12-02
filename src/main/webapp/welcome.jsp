<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     
     <%
         
        response.setHeader("cache-Control", "no-cache, no-store, must-revalidate"); //for whenever we logout and press back arrow it doesnt go back
     
        if(session.getAttribute("username")==null)
        {
        	response.sendRedirect("login.jsp"); //ifsomeone directly go to welcome page then  rediect to login page
        	
        }
     
     
     %>


      Welcome ${username}
      
      <a href="videos.jsp">Videos Here</a>
      
      <form action="Logout" method="post">
          <input type="submit" value="Logout">
      </form>

</body>
</html>