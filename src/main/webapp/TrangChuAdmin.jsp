<!-- TrangChuAdmin.jsp -->
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alex Lap - Admin</title>
    <link rel="stylesheet" href="css/TrangChuAdmin_style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet">
</head>
<body>
    <!-- HEADER -->
    <div class="header">
        <img src="img/logo.png" alt="Logo" class="logo-small">
        <span class="shop-name">Admin Page</span>

        <div class="nav-icons">
            <a href="LogoutServlet" class="logout-btn">Đăng xuất</a>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="admin-container">
        <!-- SIDEBAR -->
        <div class="sidebar">
            <a href="HienThiSP" class="sidebar-btn">📦 Quản lý sản phẩm</a>
            <a href="HienThiUser" class="sidebar-btn">👤 Quản lý tài khoản</a>
            <a href="OrderManageServlet" class="sidebar-btn">📄 Quản lý đơn hàng</a>
            <a href="StatisticServlet" class="sidebar-btn">📊 Thống kê</a>
        </div>

        <!-- MAIN -->
        <div class="main-content">
            <div class="dashboard-container">
                <h3>Kết quả kinh doanh</h3>
                <div class="stats-container">
                    <div class="stat-box revenue">
                        <h4>Tổng doanh thu <span class="unit">(đồng)</span></h4>
                        <p class="stat-value">${totalRevenue}</p>
                    </div>
                    <div class="stat-box orders">
                        <h4>Tổng đơn hàng <span class="unit">(đơn)</span></h4>
                        <p class="stat-value">${totalOrders}</p>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>

</html>
