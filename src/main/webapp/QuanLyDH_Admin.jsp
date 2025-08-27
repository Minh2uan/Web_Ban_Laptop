<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản lý đơn hàng - Admin</title>
    <link rel="stylesheet" href="css/QuanLyDH_Admin_style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet">
    <!-- Add Font Awesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css">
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
            <h2>Quản lý đơn hàng</h2>

            <!-- Table of Orders -->
            <table>
                <thead>
                    <tr>
                        <th>Mã Đơn</th>
                        <th>Tên Khách Hàng</th>
                        <th>Ngày Tạo</th>
                        <th>Tổng Tiền</th>
                        <th>PTTT</th>
                        <th>Trạng Thái Xử Lý</th>
                        <th>Thao tác</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td><a href="OrderDetailServlet?id=123">123</a></td> <!-- Mã Đơn clickable -->
                        <td>Minh Quân</td>
                        <td>15/10/2004</td>
                        <td>100</td>
                        <td>Tiền Mặt</td>
                        <td>
                            <!-- Form to update the order status -->
                            <form action="UpdateOrderStatusServlet" method="POST">
                                <input type="hidden" name="orderId" value="123"> <!-- Order ID -->
                                <select name="status" class="order-status">
                                    <option value="Chờ xác nhận">Chờ xác nhận</option>
                                    <option value="Đang xử lý">Đang xử lý</option>
                                    <option value="Đang giao">Đang giao</option>
                                    <option value="Hoàn thành">Hoàn thành</option>
                                </select>
                                <!-- Update button to submit the form -->
                                <button type="submit" class="btn btn-update-status">Cập nhật</button>
                            </form>
                        </td>
                        <td>
                            <!-- View Order Details Icon -->
                            <a href="OrderDetailServlet?id=123" class="icon-btn icon-eye" title="Xem chi tiết đơn hàng">
                                <i class="fas fa-eye"></i>
                            </a>
                            <!-- Delete icon -->
                            <span class="icon-btn icon-delete" onclick="confirmDelete('250805650')">
                                <i class="fas fa-trash-alt"></i>
                            </span>
                        </td>
                    </tr>
                    <!-- Add more rows as needed -->
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
