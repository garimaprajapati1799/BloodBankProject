<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration page</title>
</head>
<body>
<center>
<h1>Blood Donor Registration Page</h1>
<form action="insert" method = "get">
<label for = "name">Donor's Name</label>
<input type = "text" name="donorName"><br><br>
<label for = "age">Donor's Age</label>
<input type = "text" name="age"><br><br>
<label for = "Blood group">Blood group</label>
<input type = "text" name="donorBloodGroup"><br><br>
<label for = "Mobile Number">Mobile Number</label>
<input type = "text" name="donorMob"><br><br>
<label for = "email">Email id</label>
<input type = "text" name="dMail"><br><br>
<label for = "Registration Date">Registration Date</label>
<input type = "date" name="dateOfRegiteration"><br><br>
<label for = "password">Password</label>
<input type = "password" name = "passsword" minlength="10" required><br><br>
<select name = "role">
<option value = "admin">Admin</option>
<option value = "donor">Donor</option>
</select>
<button>Submit</button>











</form>






</center>
</body>
</html>