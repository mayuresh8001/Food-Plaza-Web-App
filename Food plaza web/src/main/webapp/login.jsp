<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ include file="header.jsp" %>

<form action="login" method="post" onsubmit="return login()">
<table border="2" style="margin-top:2px">
<caption style="color:pink"><h1>Registration</h1></caption>

<tr>
<td><label for="type">select type:</label></td>
<td>
<select id="type" name="type">
<option>select</option>
<option value="admin">admin</option>
<option value="user">user</option>
</select></td>
<td><span id="s_error" style="color:red"></span></td>
</tr>



<tr>
<td><label for="email">enter the email:</label>
<td><input type="email" id="email" name="email" placeholder="enter email"><td>
<td><span id="e_error" style="color:red"></span></td>
</tr>

<tr>
<td><label for="pass">enter the password:</label>
<td><input type="passward" id="pass" name="pass" placeholder="enter password"><td>
<td><span id="p_error" style="color:red"></span></td>
</tr>
</table>
<button type="submit" name="action" value="login">submit</button>
<button type="reset">clear</button>




<%@ include file="footer.jsp" %>
</body>
</html>