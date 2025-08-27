<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi tiết đơn hàng - Admin</title>
    <link rel="stylesheet" href="css/ChiTietDH_Admin_style.css">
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
            <a href="ProductManageServlet" class="sidebar-btn">📦 Quản lý sản phẩm</a>
            <a href="AccountManageServlet" class="sidebar-btn">👤 Quản lý tài khoản</a>
            <a href="OrderManageServlet" class="sidebar-btn">📄 Quản lý đơn hàng</a>
            <a href="StatisticServlet" class="sidebar-btn">📊 Thống kê</a>
        </div>

        <!-- MAIN CONTENT AREA -->
        <div class="main-content">
            <h2>Chi tiết đơn hàng</h2>
            
            <!-- Order Info Section -->
            <div class="order-info">
                <div class="info-item">
                    <span class="label">Mã đơn hàng:</span>
                    <span class="value">250813278556928970</span>
                </div>
                <div class="info-item">
                    <span class="label">Người mua:</span>
                    <span class="value">Quân Minh</span>
                </div>
                <div class="info-item">
                    <span class="label">Ngày tạo:</span>
                    <span class="value">13/08/2025 16:40</span>
                </div>
                <div class="info-item">
                    <span class="label">Trạng thái xử lý:</span>
                    <span class="value">Hoàn thành</span>
                </div>
                <div class="info-item">
                    <span class="label">Phương thức thanh toán:</span>
                    <span class="value">Tiền Mặt</span>
                </div>
                <div class="info-item">
                    <span class="label">Số điện thoại người nhận:</span>
                    <span class="value">0349996408</span>
                </div>
                <div class="info-item">
                    <span class="label">Địa chỉ người nhận:</span>
                    <span class="value">Hà Nội, Việt Nam</span>
                </div>
            </div>

            <!-- Product Details Section -->
            <div class="product-details">
                <h3>Thông tin sản phẩm</h3>
                <table>
                    <thead>
                        <tr>
                            <th>Mã sản phẩm</th>
                            <th>Tên sản phẩm</th>
                            <th>Số lượng</th>
                            <th>Đơn giá</th>
                            <th>Thành tiền</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>250805651</td>
                            <td>Kem dưỡng</td>
                            <td>1</td>
                            <td>300,000</td>
                            <td>300,000</td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <!-- Order Summary Section -->
            <div class="order-summary">
                <div class="summary-item">
                    <span class="label">Giảm giá:</span>
                    <span class="value">0</span>
                </div>
                <div class="summary-item">
                    <span class="label">Phí vận chuyển:</span>
                    <span class="value">0</span>
                </div>
                <div class="summary-item">
                    <span class="label">Tổng cộng:</span>
                    <span class="value">300,000</span>
                </div>
                <div class="summary-item">
                    <span class="label">Tổng thanh toán:</span>
                    <span class="value">300,000</span>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
