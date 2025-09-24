<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="vn.edu.hcmute.fit.ex13.User" %>
<%
    User user = (User) request.getAttribute("user");
%>
<html>
<head>
    <title>Cập nhật người dùng</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<h2>Cập nhật thông tin</h2>
<form action="UsersServlet" method="post">
    <input type="hidden" name="action" value="add_user"/>
    Email: <input type="text" name="email"/><br/>
    Họ: <input type="text" name="firstname"/><br/>
    Tên: <input type="text" name="lastname"/><br/>
    <input type="submit" value="Thêm"/>
</form>
</body>
</html>