<%@page import="bean.ProductDetail_bean"%>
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
            <h2>Chi Tiết Sản Phẩm</h2>
            
            <!-- hiển thị thông báo:thành công hay thất bại -->
            <% 
    			String message = (String) request.getAttribute("message");
   			  	String error = (String) request.getAttribute("error");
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
    			ProductDetail_bean sp = (ProductDetail_bean) request.getAttribute("sanPhamChiTiet");
			%>
            <!-- Form for adding product -->
            <form action="HienThiChiTietSP_Admin" method="POST">
   				 
   				 <!-- giữ lại product_detail_id để gửi khi cập nhật, người dùng không thể thấy -->
    			<input type="hidden" name="product_detail_id" value="<%= sp != null ? sp.getProductDetail_id() : "" %>">

    			<div class="form-section compact">
        			<h3>Thông tin cơ bản</h3>
        		<div class="form-group">
        
            	<div class="form-half">
                	<label for="TenSP">Tên thương hiệu</label>
                	<input type="text" id="TenSP" name="TenSP" 
                       value="<%= sp != null ? sp.getBrandName() : "" %>" readonly>
            	</div>
            	<div class="form-half">
                	<label for="DongSP">Dòng sản phẩm *</label>
                	<input type="text" id="DongSP" name="DongSP" 
                       value="<%= sp != null ? sp.getProductLineName() : "" %>" readonly>
            	</div>
        		</div>
        		<div class="form-group">
            		<div class="form-half">
                		<label for="sku">Mã sản phẩm - SKU</label>
                		<input type="text" id="sku" name="sku" 
                       	value="<%= sp != null ? sp.getSku() : "" %>" readonly>
            		</div>
            		<div class="form-half">
                		<label for="productName">Tên sản phẩm *</label>
                		<input type="text" id="productName" name="productName" 
                       value="<%= sp != null ? sp.getProductName() : "" %>" readonly>
            		</div>
        		</div>

        		<div class="form-group">
            		<div class="form-half">
                		<label for="color">Màu sắc *</label>
                		<input type="text" id="color" name="color" 
                       value="<%= sp != null ? sp.getColor() : "" %>" required>
            		</div>
            		<div class="form-half">
                		<label for="quantity">Số lượng *</label>
                		<input type="number" id="quantity" name="quantity" 
                       value="<%= sp != null ? sp.getQuantity() : "" %>" required>
            		</div>
        		</div>

        		<div class="form-group">
            		<div class="form-half">
                		<label for="config">Cấu hình *</label>
                		<input type="text" id="config" name="config" 
                       value="<%= sp != null ? sp.getConfig() : "" %>" required>
            		</div>
            
            		<div class="form-half  gap">
    					<label for="price">Giá tiền *</label>
    					<input type="text" id="price" name="price"
           					value="<%= sp != null ? new java.text.DecimalFormat("#,###").format(sp.getPrice()) : "" %>" 
           					required>
					</div>

<script>
    const priceInput = document.getElementById('price');

    // Khi người dùng nhập thì format số
    priceInput.addEventListener('input', function(e) {
        let value = this.value.replace(/\D/g, ""); // bỏ ký tự không phải số
        if (value) {
            this.value = parseInt(value, 10).toLocaleString('vi-VN');
        }
    });

    // Trước khi submit thì bỏ format (trả về số thô)
    priceInput.form.addEventListener('submit', function() {
        priceInput.value = priceInput.value.replace(/\D/g, "");
    });
</script>
        </div>

        	<h3>Hình ảnh</h3>
        	<div class="form-group">
            	<div class="form-half">
                	<input type="text" id="image" name="image_url" 
                       value="<%= sp != null ? sp.getImageUrl() : "" %>" required>
            	</div>
        	</div>
    	</div>

    	<div class="form-actions">
        	<button type="button" class="btn btn-cancel" onclick="window.location.href='HienThiSP'">Quay Lại</button>
        	<button type="submit" class="btn btn-primary">Cập nhật</button>
    	</div>
		</form>

        </div>
    </div>
</body>
</html>
