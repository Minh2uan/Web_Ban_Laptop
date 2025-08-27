<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.User_bean, bean.ProductDetail_bean" %>
<%@ page import="java.text.DecimalFormat" %>


<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alex Lap - Đặt Hàng</title>
    <link rel="stylesheet" href="css/Order_style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet">
</head>
<body>
    <div class="header">
        <img src="img/logo.png" alt="Logo" class="logo-small">
        <span class="shop-name">Alex Lap</span>
        
        <form action="TimKiemSP_User" method="GET" class="search-container">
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
    
   
    <div class="container">
    	
    	<!-- Hiển thị lỗi -->
    	<% if (request.getAttribute("orderErrorMessage") != null) { %>
    		<div style="color:red; font-weight:bold;">
        		<%= request.getAttribute("orderErrorMessage") %>
    		</div>
		<% } %>

		<% if (request.getAttribute("confirmErrorMessage") != null) { %>
    		<div style="color:red; font-weight:bold;">
        		<%= request.getAttribute("confirmErrorMessage") %>
    		</div>
		<% } %>
        
        <!-- Header -->
        <div class="cart-header">
            <div class="header-item">Sản Phẩm</div>
            <div class="header-item">Giá</div>
            <div class="header-item">Số lượng</div>
            <div class="header-item">Tổng Tiền</div>
        </div>

        <!-- Lấy thông tin được setAttribute để gửi -->
        <%
    		// Lấy user từ session
    		User_bean user = (User_bean) session.getAttribute("userLogin");

    		// Lấy sản phẩm từ request (Servlet phải setAttribute trước)
    		ProductDetail_bean product = (ProductDetail_bean) request.getAttribute("product");

    		// Các tham số số lượng và tổng tiền (Servlet cũng nên setAttribute)
    		Integer quantity = (Integer) request.getAttribute("quantity");
    		Double totalAmount = (Double) request.getAttribute("totalAmount");
   		%>
   		
   		<!-- Định dạng lại tiền -->
   		<%
    		DecimalFormat formatter = new DecimalFormat("#,### VNĐ");
		%>

 		<!-- Cart Item -->
        <% if (product != null) { %>
        <div class="cart-item">
            <div class="product-cell">
                <a href="HienThiChiTietSP_User?product_detail_id=<%= product.getProductDetail_id() %>" class="product-name-link">
                    <img src="img/<%= product.getImageUrl() %>" alt="Product Image" class="product-image">
                    <span class="product-name"><%= product.getProductName() %></span>
                </a>
            </div>
            
            <div class="price-cell"><%= formatter.format(product.getPrice()) %></div>
            
            <div class="quantity-cell">
                <input type="number" value="<%= quantity %>" min="1" class="quantity-input" readonly>
            </div>
            <div class="total-cell"><%= formatter.format(totalAmount) %></div>
        </div>
        
        
        <% } else { %>
            <p style="color: red;">Không có sản phẩm trong giỏ hàng!</p>
        <% } %>
        
        
        
        <!-- FORM THÔNG TIN KHÁCH HÀNG -->
        <form action="XacNhanDatHang" method="POST" class="customer-info-form">
            <h2>Thông tin khách hàng</h2>
            
			
			
            
            <label>Họ và tên:</label>
            <input type="text" name="fullName" value="<%= (user != null) ? user.getFullname() : "" %>" required>

            <label>Số điện thoại:</label>
            <input type="text" name="phone" value="<%= (user != null) ? user.getPhone_number() : "" %>" required>

            <label>Địa chỉ giao hàng:</label>
            <input type="text" name="address" value="<%= (user != null) ? user.getAddress() : "" %>" required>

            <label>Phương thức thanh toán:</label>
            <select name="paymentMethod" required>
                <option value="COD">Thanh toán khi nhận hàng (COD)</option>
                <option value="ONLINE">Thanh toán Online</option>
            </select>

            <% if (product != null) { %>
                <input type="hidden" name="productDetailId" value="<%= product.getProductDetail_id() %>">
            <% } %>
            <input type="hidden" name="quantity" value="<%= quantity %>">
            <input type="hidden" name="totalAmount" value="<%= totalAmount %>">

            <!-- Tổng Giỏ Hàng -->
            <div class="cart-totals">
                <p>Tổng cộng: <span class="total" id="total"><%= formatter.format(totalAmount) %></span></p>
                <button type="submit" class="order-btn">Xác Nhận Đặt Hàng</button>
            </div>
        </form>

    </div>
</body>
</html>
