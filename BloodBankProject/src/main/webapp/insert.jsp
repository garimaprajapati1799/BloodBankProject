<%@ page import = "com.dao.BloodDonorRegisterationDao"%>
<%@ page import = "java.text.SimpleDateFormat" %>
<jsp:useBean id="d" class = "com.pojo.Donordetails"></jsp:useBean>
<jsp:setProperty property="*" name="d"/>
<%

boolean b= BloodDonorRegisterationDao.saveDonorsDetails(d);
String message;
if(b)
	message = "Data inserted";
else
	message ="Data not inserted";

%>
<html>
<body>
<h1><%= message %></h1>
</body>
</html>
