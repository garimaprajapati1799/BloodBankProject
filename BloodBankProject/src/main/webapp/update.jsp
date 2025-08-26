<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update page</title>
</head>
<body>
<%
request.getAttribute("d");
request.getAttribute("uid");

%>
<center>
<h1>Blood Donor Update Page</h1>
<form action="update" method = "post">
<input type="hidden" name="uid" value="${uid }">
<label for = "dId">Donor's id</label>
<input type = "text" name = "dId" value = "${d.getdId()}" readonly><br><br>
<label for = "name">Donor's Name</label>
<input type = "text" name="donorName" value = "${d.getDonorName()}"><br><br>
<label for = "age">Donor's Age</label>
<input type = "text" name="age" value = "${d.getAge()}"><br><br>
<label for = "Blood group">Blood group</label>
<input type = "text" name="donorBloodGroup" value = "${d.getDonorBloodGroup()}"><br><br>
<label for = "Mobile Number">Mobile Number</label>
<input type = "text" name="donorMob" value = "${d.getDonorMob()}"><br><br>
<label for = "email">Email id</label>
<input type = "text" name="dMail" value = "${d.getdMail()}"><br><br>
<label for = "Registration Date">Registration Date</label>
<input type = "date" name="dateOfRegiteration" value = "${d.getDateOfRegiteration()}"><br><br>


<button>Update</button>










</form>






</center>
</body>
</html>