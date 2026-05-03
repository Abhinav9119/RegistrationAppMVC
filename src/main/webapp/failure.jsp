<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FAILURE</title>
</head>
<body>
<h1>  Failed to register</h1>
<%
String name =(String) session.getAttribute("name");
%>
<h2>Boom.. <%= name %> you have failed to register this web app</h2>

</body>
</html>