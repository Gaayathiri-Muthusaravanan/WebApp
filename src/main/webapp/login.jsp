<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		<%
	Object obj = session.getAttribute("error");

	if (obj != null) {
		String error = (String) obj;
		out.println(error);
	}
	
	// if userbean is created than redirect to success page
	%>
	<form action="login" method="post">
		User Name : <input name="userName"> <br> <br>
		Password : <input type="password" name="password"><br> <br>
		<input type="submit" name="login">
		
	</form>
</body>
</html>