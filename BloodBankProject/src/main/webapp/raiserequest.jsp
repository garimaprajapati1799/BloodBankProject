<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
<%
String id= request.getParameter("uid");
%>

<h1>Raise Request Form</h1>
<form action ="raiseRequest" method = "get">
<input type = "hidden"  name = "userid" value=<%=id %>>
<label for = "pname">Patient's Name</label>
<input type ="text" name = "pname"><br><br>
<label for = "Mobile Number">Mobile Number</label>
<input type ="text" name = "pmobile" maxlength = "10" required><br><br>
<label for = "Bgroup">Blood Group</label>
<input type ="text" name = "Bgroup"><br><br>
<label for = "age">Patient's Age</label>
<input type ="text" name = "age"><br><br>
<button>Raise Request</button>
</form>
<table>

</table><br><br>

</center>
</body>
</html>
</center>
</body>
</html>