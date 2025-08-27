<%@page import="bean.ProductDetail_bean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alex Lap - Tìm Kiếm Sản Phẩm</title>
    <link rel="stylesheet" href="css/ChiTietSP_User_style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet">
</head>
<body>
    <div class="header">
        <img src="img/logo.png" alt="Logo" class="logo-small">
        <span class="shop-name">Alex Lap</span>
        
        <!-- Thanh tìm kiếm -->
        <form action="TimKiemSP_User" method="POST" class="search-container">
            <div class="search-wrapper">
                <img src="img/search.png" alt="Tìm kiếm" class="search-icon"> <!-- Biểu tượng kính lúp -->
                <input type="text" name="query" placeholder="Bạn muốn mua gì hôm nay?" class="search-input" required>
            </div>
        </form>
        <div class="nav-icons">
            <a href="cart.jsp" class="icon-cart"><img src="img/shopping-cart.png" alt="Giỏ hàng">Giỏ hàng</a>
            <a href="" class="icon-user"><img src="img/user.png" alt="Người dùng">Tên người dùng</a>
        </div>
    </div>
    
    <!-- Phần quảng cáo -->
    <div class="advertisement">
    <div class="main-ad">
        <img src="img/ad_main1.png" alt="Laptop chính" class="main-ad-image"> <!-- Hình ảnh laptop chính -->
    </div>
    <div class="side-ads">
        <img src="img/ad_2.jpg" alt="Laptop 1" class="side-ad-image">
        <div class="ad-spacing"></div> <!-- Khoảng cách giữa hai ảnh nhỏ -->
        <img src="img/ad_3.jpg" alt="Laptop 2" class="side-ad-image">
    </div>
    <div class="ad-info">
        <h2>THƯƠNG HIỆU NỔI BẬT	</h2>
        <p class = "highlight">MacBook Pro 14 M4</p>
        <p>Hiệu năng </p>
		<p class = "highlight1">Pro hết mức.</p>
        <button class="check-button">Xem ngay</button>
    </div>
</div>
<!-- Các brand -->
	<div class="brand-title">
    <h2>Khám Phá Những Thương Hiệu Hàng Đầu</h2>
	</div>
    
    <form action="TimKiemSP_User" method="GET" class="brand-search-form">
    <div class="button-group">
        <button type="submit" name="product" value="Macbook" class="product-button">Macbook</button>
        <button type="submit" name="product" value="Lenovo" class="product-button">Lenovo</button>
        <button type="submit" name="product" value="DELL" class="product-button">DELL</button>
    </div>
</form>
	
<!-- chi tiết sp -->
<%
    ProductDetail_bean sp = (ProductDetail_bean) request.getAttribute("sanPhamChiTiet");
%>
<div class="product-detail-container">
        <% if (sp != null) { %>
            <div class="product-image">
                <h1 class="product-name"><%= sp.getProductName() %></h1>
                <img src="img/<%=sp.getImageUrl()%>" alt="<%= sp.getProductName() %>" />
            </div>

            <div class="product-info">
                <h2>Thông Số Kỹ Thuật</h2>
                <div class="specifications">
                    <ul>
                        <li><strong>Thương hiệu:</strong> <%= sp.getBrandName() %></li>
                        <li><strong>Dòng sản phẩm:</strong> <%= sp.getProductLineName() %></li>
                        <li><strong>Màu sắc:</strong> <%= sp.getColor() %></li>
                        <li><strong>Cấu hình:</strong> <%= sp.getConfig() %></li>
                        <li><strong>Số lượng còn:</strong> <%= sp.getQuantity() %></li>
                        <li><strong>Giá:</strong> <%= new java.text.DecimalFormat("#,###").format(sp.getPrice()) %> VND</li>

                    </ul>
                </div>

                <div class="action-buttons">
                    <!-- Nút "Thêm vào giỏ" -->
                    <form action="GioHangServlet" method="POST">
                        <input type="hidden" name="action" value="add_to_cart">
                        <input type="hidden" name="productDetailId" value="<%= sp.getProductDetail_id() %>">
                        <button type="submit" class="add-to-cart-button">Thêm vào giỏ</button>
                    </form>

                    <!-- Nút "Mua ngay" -->
                    <form action="DatHang" method="POST">
                        <input type="hidden" name="action" value="buy_now">
                        <input type="hidden" name="product_detail_id" value="<%= sp.getProductDetail_id() %>">
                        <button type="submit" class="buy-now-button">Mua ngay</button>
                    </form>
                </div>
            </div>
        <% } else { %>
            <p>Không tìm thấy sản phẩm.</p>
        <% } %>
    </div>
</body>
</html>