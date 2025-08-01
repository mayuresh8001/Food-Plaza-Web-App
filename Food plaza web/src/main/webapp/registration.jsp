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
<form action="customer" method="post" onsubmit="return customer()">
<table border="2" style="margin-top:2px">
<caption style="color:pink"><h1>Registration</h1></caption>

<tr>
<td><label for="c_name">enter name</label></td>
<td><input type="text" id="c_name" name="c_name" placeholder="enter name"></td>
<td><span id="n_error" style="color:red"> </span></td>
</tr>

<tr>
<td><label for="c_email">enter email</label></td>
<td><input type="text" id="c_email" name="c_email" placeholder="enter email"></td>
<td><span id="e_error" style="color:red"> </span></td>
</tr>


<tr>
<td><label for="c_pass">enter password</label></td>
<td><input type="text" id="c_pass" name="c_pass" placeholder="enter password"></td>
<td><span id="p_error" style="color:red"> </span></td>
</tr>

<tr>
<td><label for="c_con">enter contact</label></td>
<td><input type="text" id="c_con" name="c_con" placeholder="enter contact"></td>
<td><span id="c_error" style="color:red"> </span></td>
</tr>

<tr>
<td><label for="c_add">enter address</label></td>
<td><input type="text" id="c_add" name="c_add" placeholder="enter addresss"></td>
<td><span id="a_error" style="color:red"> </span></td>
</tr>


</table>
<button type="submit" name="action" value="add">submit</button>
<button type="clear">clear</button>

<%@ include file="footer.jsp" %>
</body>
</html>