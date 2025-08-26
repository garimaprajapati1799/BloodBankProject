<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix = "c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Dashboard</title>
</head>
<body>
<center>
<%
request.getAttribute("d");
%>

<h1>User Dashboard</h1>

<input type = "hidden"  value= "${d.getdId()}" name ="userid">
<a href = "raiserequest.jsp?uid=${d.getdId()}">Raise Request</a><br><br>
<a href = "viewRaiseRequest?uid=${d.getdId()}">View Raised Requests</a>/<a href = "viewAllRequest?uid=${d.getdId()}">View All Request</a><br><br>
<c:if test = "${d.getRole()=='admin' }">
<a href = "view?uid=${d.getdId()}">view donor details</a>
<br><br>
</c:if>
</form>
<table>
 
</table><br><br>

</center>
</body>
</html>