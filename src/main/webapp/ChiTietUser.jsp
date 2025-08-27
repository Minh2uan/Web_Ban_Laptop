<%@page import="bean.User_bean"%>
<%@ page import="java.text.DecimalFormat" %>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi tiết sản phẩm - Admin</title>
    <link rel="stylesheet" href="css/ThemSP_style.css">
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

        <!-- MAIN CONTENT AREA -->
        <div class="main-content">
            <!-- Add Product Title -->
            <h2>Chi Tiết Khách Hàng</h2>
            
            <!-- hiển thị thông báo:thành công hay thất bại -->
            <% 
    			String message = (String) request.getAttribute("msg");
   			  	String error = (String) request.getAttribute("msgf");
			%>

			<% if (message != null) { %>
    		<div style="color: green; font-weight: bold;">
        		<%= message %>
    		</div>
			<% } %>

			<% if (error != null) { %>
    		<div style="color: red; font-weight: bold;">
        		<%= error %>
    		</div>
			<% } %>
			
			<%
    			User_bean ub = (User_bean) request.getAttribute("ChiTietUser");
			%>
            <!-- Form for adding product -->
            <form action="HienThiChiTiet_User" method="POST">
   				 
   				 <!-- giữ lại product_detail_id để gửi khi cập nhật, người dùng không thể thấy -->
    			<input type="hidden" name="User_id" value="<%= ub != null ? ub.getUser_id() : "" %>">

    			<div class="form-section compact">
        			<h3>Thông tin cơ bản</h3>
        		<div class="form-group">
        
            <div class="form-half">
                <label for="TenDN">Tên Đăng Nhập</label>
                <input type="text" id="TenDN" name="TenDN" 
                       value="<%= ub != null ? ub.getUserName() : "" %>" required>
            </div>
            <div class="form-half">
                <label for="TenKH">Tên Khách Hàng *</label>
                <input type="text" id="TenKH" name="TenKH" 
                       value="<%= ub != null ? ub.getFullname() : "" %>" required>
            </div>
        </div>
        <div class="form-group">
            <div class="form-half">
                <label for="Pass">Mật Khẩu</label>
                <input type="text" id="Pass" name="Pass" 
                       value="<%= ub != null ? ub.getPassword() : "" %>" required>
            </div>
            <div class="form-half">
                <label for="email">Email *</label>
                <input type="text" id="email" name="email" 
                       value="<%= ub != null ? ub.getEmail() : "" %>" required>
            </div>
        </div>

        <div class="form-group">
            <div class="form-half">
                <label for="SĐT">SĐT *</label>
                <input type="text" id="SĐT" name="SĐT" 
                       value="<%= ub != null ? ub.getPhone_number() : "" %>" required>
            </div>
            <div class="form-half">
                <label for="Address">Địa Chỉ *</label>
                <input type="text" id="Address" name="Address" 
                       value="<%= ub != null ? ub.getAddress() : "" %>" required>
            </div>
        </div>

        <div class="form-group">
            <div class="form-half">
                <label for="role">Vai Trò *</label>
                <input type="text" id="role" name="role" 
                       value="<%= (ub != null) ? (ub.getRole() == 0 ? "Admin" : "User") : ""  %>" required>
            </div>
            
         </div>
    </div>

    <div class="form-actions">
        <button type="button" class="btn btn-cancel" onclick="window.location.href='HienThiUser'">Quay Lại</button>
        <button type="submit" class="btn btn-primary">Cập nhật</button>
    </div>
</form>

        </div>
    </div>
</body>
</html>
