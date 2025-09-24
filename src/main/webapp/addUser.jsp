<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Thêm người dùng</title>
  <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<h2>Thêm người dùng mới</h2>
<form action="UsersServlet" method="post">
  <input type="hidden" name="action" value="add_user"/>
  Email: <input type="text" name="email"/><br/>
  Họ: <input type="text" name="lastname"/><br/>
  Tên: <input type="text" name="firstname"/><br/>
  <input type="submit" value="Thêm"/>
</form>
<br>
<a href="UsersServlet?action=displayUsers">Quay lại danh sách</a>
</body>
</html>