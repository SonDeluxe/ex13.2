<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, vn.edu.hcmute.fit.ex13.User" %>
<html>
<head>
    <title>Quản lý người dùng</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<h2>Danh sách người dùng</h2>
<table border="1">
    <tr>
        <th>Email</th>
        <th>Họ</th>
        <th>Tên</th>
        <th>Hành động</th>
    </tr>
    <%
        List<User> users = (List<User>) request.getAttribute("users");
        if (users != null) {
            for (User u : users) {
    %>
    <tr>
        <td><%= u.getEmail() %></td>
        <td><%= u.getLastName() %></td>
        <td><%= u.getFirstName() %></td>
        <td>
            <a href="UsersServlet?action=display_user&email=<%= u.getEmail() %>">Sửa</a> |
            <a href="UsersServlet?action=delete_user&email=<%= u.getEmail() %>">Xóa</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>
<br>
<a href="addUser.jsp">Thêm người dùng mới</a>
</body>
</html>