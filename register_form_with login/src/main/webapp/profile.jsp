<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="co.in.model.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  	<%  Attribute a = (Attribute)session.getAttribute("name");   
       %>
     <%= a.getEmail() %><br>
     
     <%= a.getName() %><br>
     <%= a.getVillage() %><br>
     <%= a.getGender() %> <br>
       <br> <br>
     <a href="logout" >Log-out</a>
  
</body>
</html>