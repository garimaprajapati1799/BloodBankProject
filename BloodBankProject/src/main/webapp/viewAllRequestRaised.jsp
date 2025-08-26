<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
%>
<table border = 1px>

<h1>All request raised</h1>
<tr>
<th>Request id</th>
<th>Patient Name</th>
<th>Patient's Age</th>
<th>Blood Group</th>
<th>Contact Number</th>

</tr>
<c:forEach items = "${list2}" var = "b">
<tr>
<td>"${b.getId()}"</td>
<td>"${b.getPname()}"</td>
<td>"${b.getpAge()}"</td>
<td>"${b.getBgroup()}"</td>
<td>"${b.getPmob()}"</td>

<td></td>
</tr>
</c:forEach>
</table>
<a href = "BackServlet?uid=${uid}">Back</a>
</center>
</body>
</html>