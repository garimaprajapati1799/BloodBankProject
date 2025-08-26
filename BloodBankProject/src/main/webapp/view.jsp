<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Donor's</title>
</head>
<body>
<center>
  <%
  
      request.getAttribute("list");
  %>
<h1>Blood Donor's Details</h1>
<table border = 1px>
<tr>
<th> id</th>
<th> Name</th>
<th> Email</th>
<th> Contact</th>
<th> Blood group</th>
<th> Date of registration</th>
<th>Age</th>
<th>Actions</th>
</tr>
<c:forEach items = "${list}" var = "a">
<tr>
<td>${a.getdId()}</td>
<td>${a.getDonorName()}</td>
<td>${a.getdMail()}</td>
<td>${a.getDonorMob()}</td>
<td>${a.getDonorBloodGroup()}</td>
<td>${a.getDateOfRegiteration()}</td>
<td>${a.getAge()}</td>
<td><a href = "update?dId=${a.getdId()}">Update</a>/<a href = "delete?dId=${a.getdId()}">Delete</a></td>
</tr>
</c:forEach>
</table>
</center>

</body>
</html>