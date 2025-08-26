<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <%@ page import= "com.pojo.Donordetails" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Request raised</title>
</head>
<body>
<center>
<%

request.getParameter("list2");
request.getParameter("uid");
 request.getParameter("d");
%>
<c:if test="${!list2.isEmpty() }">
<table border = 1px>

<h1>All request raised</h1>
<tr>
<th>Request id</th>
<th>Patient Name</th>
<th>Patient's Age</th>
<th>Blood Group</th>
<th>Contact Number</th>

<c:if test = "${d.getRole()=='admin' }"><th>Action</th></c:if>


</tr>
<c:forEach items = "${list2}" var = "b">
<tr>
<td>"${b.getId()}"</td>
<td>"${b.getPname()}"</td>
<td>"${b.getpAge()}"</td>
<td>"${b.getBgroup()}"</td>
<td>"${b.getPmob()}"</td>
<c:if test = "${d.getRole()=='admin' }">
<td><a href="DeleteForAdmin?id=${b.getId()}&uid=${uid}">Delete</a></td>
</c:if>

<td></td>
</tr>
</c:forEach>
</table>
</c:if>
<c:if test="${list2.isEmpty() }">
<h2>No Request Raised  !!</h2>
</c:if>
<a href = "BackServlet?uid=${uid}">Back</a>
</center>
</body>
</html>