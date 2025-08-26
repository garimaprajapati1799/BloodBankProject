<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Request raised</title>
</head>
<body>
<center>
<%
request.getParameter("list1");
request.getParameter("uid");
%>
<h1>Request raised by you</h1>
<c:if test="${!list1.isEmpty() }">
<table border = 1px>


<tr>
<th>Request id</th>
<th>Patient Name</th>
<th>Patient's Age</th>
<th>Blood Group</th>
<th>Contact Number</th>
<th>Action</th>
</tr>
<c:forEach items = "${list1}" var = "b">
<tr>
<td>"${b.getId()}"</td>
<td>"${b.getPname()}"</td>
<td>"${b.getpAge()}"</td>
<td>"${b.getBgroup()}"</td>
<td>"${b.getPmob()}"</td>
<td><a href="deleteRequest?id=${b.getId()}&uid=${b.getUid()}">Delete</a></td>

</tr>
</c:forEach>
</table>
</c:if>
<c:if test="${list1.isEmpty() }">
<h2>No Request Raised by You !!</h2>
</c:if>
<a href = "BackServlet?uid=${uid}">Back</a>
</center>
</body>
</html>