<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alex Lap - Đặt Hàng Thành Công</title>
    <link rel="stylesheet" href="css/XacNhanDatHang_style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet">
</head>
<body>
    <!-- Giữ nguyên header -->
    <div class="header">
        <img src="img/logo.png" alt="Logo" class="logo-small">
        <span class="shop-name">Alex Lap</span>
        <form action="SearchServlet" method="GET" class="search-container">
            <div class="search-wrapper">
                <img src="img/search.png" alt="Tìm kiếm" class="search-icon">
                <input type="text" name="query" placeholder="Bạn muốn mua gì hôm nay?" class="search-input" required>
            </div>
        </form>
        <div class="nav-icons">
            <a href="cart.jsp" class="icon-cart"><img src="img/shopping-cart.png" alt="Giỏ hàng">Giỏ hàng</a>
            <a href="#" class="icon-user"><img src="img/user.png" alt="Người dùng">Tên người dùng</a>
        </div>
    </div>

    <!-- Nội dung đặt hàng thành công -->
    <div class="container">
        <div class="success-container">
            <div class="success-icon">✅</div>
            <h1>Đặt hàng thành công!</h1>
            <p>Cảm ơn bạn đã mua hàng tại Alex Lap</p>
			<a href="HienThiSP_User" class="back-btn">Tiếp tục mua hàng</a>
        </div>
    </div>
</body>
</html>
