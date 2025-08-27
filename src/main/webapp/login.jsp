<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alex Lap - Đăng Nhập</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="header">
        <img src="img/logo.png" alt="Logo" class="logo-small">
        <span class="shop-name">Alex Lap</span>
         <nav class="nav-menu">
        <ul>
            <li><a href="#">Trang Chủ</a></li>
            <li><a href="#">Mua Sắm</a></li>
            <li><a href="#">Chúng Tôi</a></li>
            <li><a href="#">Hỗ Trợ</a></li>
        </ul>
    </nav>
    </div>

	
    <div class="main-container no-left">
    <div class="image-container"> <!-- Thêm div bao quanh ảnh -->
        <img src="img/unnamed.png" alt="Mô tả ảnh" class="responsive-img">
    </div>
    <div class="right-panel">
        <h2>Đăng nhập</h2>
        
        <form action="DangNhap" method="post">
            <input type="text" name="usernameOrEmail" placeholder="Tên đăng nhập hoặc Email" required>
            <input type="password" name="password" placeholder="Mật khẩu" required>
            <button type="submit">Đăng nhập</button>
        </form>
 		
 		<!-- hiển thị thông báo khi 1 trong 2 trường sai -->
 		<% String msg = (String) request.getAttribute("msg"); 
   			if (msg != null) { %>
   			<p style="color:red; font-weight: bold;"><%= msg %></p>
			<% } %>
			
			
        <div class="extra-links">
            <a href="#">Quên mật khẩu?</a>
            
            <%--DangKi:chinh la DangKi.java (servelet) - controller --%>
            <p>Chưa có tài khoản? <a href="DangKi">Đăng ký</a></p>
        </div>
    </div>
    
</div>
</body>
</html>
