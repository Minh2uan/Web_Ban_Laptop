<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm Sản Phẩm - Admin</title>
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
            <h2>Thêm Mới Sản Phẩm</h2>
			
	<% 
    	String message = (String) request.getAttribute("message");
    	// Chỉ hiển thị khi có thông báo và không phải "thành công"
    	if (message != null && !message.contains("thành công")) { 
	%>
    <div style="padding:10px; border-radius:5px; margin-bottom:15px;
                background-color:#f8d7da;
                color:#721c24;
                border:1px solid #f5c6cb;">
        <%= message %>
    </div>
	<% } %>
            <!-- Form for adding product -->
            <form action="ThemSP" method="POST">
                <!-- Basic Info Section with compact layout -->
                <div class="form-section compact">
                    <h3>Thông tin cơ bản</h3>
                    <div class="form-group">
                        <div class="form-half">
                            <label for="sku">Tên thương hiệu</label>
                            <input type="text" id="TenSP" name="TenSP" placeholder="Tên thương hiệu" required>
                        </div>
                        <div class="form-half">
                            <label for="productName">Dòng sản phẩm *</label>
                            <input type="text" id="DongSP" name="DongSP" placeholder="Nhập dòng sản phẩm" required>
                        </div>
                    </div>
                    <div class="form-group">
                        <div class="form-half">
                            <label for="sku">Mã sản phẩm - SKU</label>
                            <input type="text" id="sku" name="sku" placeholder="Mã sản phẩm" required>
                        </div>
                        <div class="form-half">
                            <label for="productName">Tên sản phẩm *</label>
                            <input type="text" id="productName" name="productName" placeholder="Nhập tên sản phẩm" required>
                        </div>
                    </div>

                    <div class="form-group">
                        <div class="form-half">
                            <label for="color">Màu sắc *</label>
                            <input type="text" id="color" name="color" placeholder="Nhập màu sắc" required>
                        </div>
                        
                        <div class="form-half">
                            <label for="price">Số lượng *</label>
                            <input type="number" id="quantity" name="quantity" placeholder="0" required>
                        </div>
                    </div>
                    <div class="form-group">
                    	<div class = "form-half">
                            <label for="color">Cấu hình *</label>
                            <input type="text" id="config" name="config" placeholder="Nhập cấu hình" required>
                        </div>
                        
                        <div class="form-half">
                            <label for="price">Giá tiền *</label>
                            <input type="number" id="price" name="price" placeholder="0" required>
                        </div>
                     		
                    </div>
                    <h3>Hình ảnh</h3>
                    <div class="form-group">
                    
                    	<div class = "form-half">
                            <input type="text" id="image" name="image" placeholder = "Nhập đường dẫn ảnh URL" required>
                        </div>
                    </div>
                </div>
       <!-- Submit Button -->
                <div class="form-actions">
                	<button type="button" class="btn btn-cancel" onclick="window.location.href='HienThiSP'">Quay Lại</button>
                    <button type="submit" class="btn btn-primary">Thêm Sản Phẩm</button>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
