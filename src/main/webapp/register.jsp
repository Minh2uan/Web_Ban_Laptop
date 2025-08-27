<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alex Lap - Đăng ký</title>
    <link rel="stylesheet" href="css/register_style.css">
</head>
<body>
    <div class="header">
        <img src="img/logo.png" alt="Logo" class="logo-small">
        <span class="shop-name">Alex Lap</span>
        <nav class="nav-menu">
            <ul>
                <li><a href="#">Home</a></li>
                <li><a href="#">Shop now</a></li>
                <li><a href="#">About Us</a></li>
                <li><a href="#">Contact & Support</a></li>
            </ul>
        </nav>
    </div>

    <div class="main-container no-left">
        <div class="right-panel">
            <h2>Tạo tài khoản</h2>
            <form action="DangKi" method="post">
                <input type="text" name="fullname" placeholder="Họ tên" required>
                <input type="text" name="username" placeholder="Tên đăng nhập" required>
                <input type="password" name="password" placeholder="Mật khẩu" required>
                <input type="text" name="phone" placeholder="Số điện thoại" required>
                <input type="email" name="email" placeholder="Email" required>
                <input type="text" name="address" placeholder="Địa chỉ" required>
                <button type="submit">Tạo tài khoản</button>
            </form>
             
             <!-- hiển thị thông báo từ servlet -->
    		 <p style="color:${msgType eq 'success' ? 'green' : 'red'}">${msg}</p>
            <div class="extra-links">
                <p>Đã có tài khoản? <a href="login.jsp">Đăng nhập</a></p>
            </div>
        </div>
    </div>
</body>
</html>