<%@ page import="javax.servlet.http.HttpServletRequest" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%String type=(String)session.getAttribute("type"); %>
<%@ include file="header.jsp" %>
<form action="login" method="post" onsubmit="return login()">
<input type="hidden" id="type" name="type" value="<%=type %>">

<%if(c_email!=null && a_email==null){ %>
<input type="hidden" id="email" name="email" value="<%=c_email%>">
<%} %>

<%if(c_email==null && a_email!=null){ %>
<input type="hidden" id="email" name="email" value="<%=a_email%>">
<%} %>

<table border="2" style="margin-top:2px">
<caption style="color:pink"><h1>Change password</h1></caption>

<tr>
<td><label for="o_pass">enter the old password:</label>
<td><input type="password" id="o_pass" name="o_pass" placeholder="enter oldpassword"><td>
<td><span id="o_error" style="color:red"></span></td>
</tr>

<tr>
<td><label for="n_pass">enter the new password:</label>
<td><input type="passward" id="n_pass" name="n_pass" placeholder="enter new password"><td>
<td><span id="n_error" style="color:red"></span></td>
</tr>

<tr>
<td><label for="c_pass">confirm password:</label>
<td><input type="passward" id="c_pass" name="c_pass" placeholder="confirm password"><td>
<td><span id="cp_error" style="color:red"></span></td>
</tr>
</table>
<button type="submit" name="action" value="change">submit</button>
<button type="reset">clear</button>
<%@ include file="footer.jsp" %>
</body>
</html>