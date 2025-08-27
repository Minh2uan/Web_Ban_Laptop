<%@page import="bean.ProductDetail_bean"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
 


<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alex Lap - Tìm Kiếm Sản Phẩm</title>
    <link rel="stylesheet" href="css/TimKiem_style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet">
</head>
<body>
    <div class="header">
        <img src="img/logo.png" alt="Logo" class="logo-small">
        <span class="shop-name">Alex Lap</span>
        
        <!-- form tìm kiếm -->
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

<!-- hiển thị lỗi từ nếu có lỗi từ db,... -->
<% if (request.getAttribute("error") != null) { %>
    <p style="color:red;">
        <%= request.getAttribute("error") %>
    </p>
<% } %>
<!-- Các sản phẩm -->

<!-- 1 dòng 4 sản phẩm: dòng 1 -->
<!-- Kết quả tìm kiếm -->
    <div class="brand-title">
    <h2>Kết quả cho: "<span style="color:red"><%= request.getAttribute("keyword") %></span>"</h2>
</div>

<div class="product-container">
    <%
        List<bean.ProductDetail_bean> list = 
            (List<ProductDetail_bean>) request.getAttribute("products");

        if (list != null && !list.isEmpty()) {
            java.text.DecimalFormat df = new java.text.DecimalFormat("#,###");

            for (bean.ProductDetail_bean p : list) {
    %>
                <div class="product-card" 
                     onclick="window.location='HienThiChiTietSP_User?product_detail_id=<%=p.getProductDetail_id()%>'">

                    <!-- Ảnh -->
                    <img src="img/<%=p.getImageUrl()%>" 
                         alt="<%=p.getProductName()%>" 
                         class="product-image">

                    <!-- Tên sản phẩm -->
                    <h3><%=p.getProductName()%></h3>

                    <!-- Giá -->
                    <p><b><%= df.format(p.getPrice()) %> VNĐ</b></p>


                    <!-- Các nút -->
                    <div class="button-container">
                        <!-- Thêm vào giỏ -->
                        <form action="AddToCartServlet" method="post" onsubmit="event.stopPropagation();">
                            <input type="hidden" name="id" value="<%=p.getProductDetail_id()%>">
                            <input type="hidden" name="price" value="<%=p.getPrice()%>">
                            <button type="submit" class="add-to-cart-button">
                                <img src="img/shopping-cart.png" alt="Giỏ hàng" class="cart-icon">
                            </button>
                        </form>

                        <!-- Mua ngay -->
                        <form action="DatHang" method="post" onsubmit="event.stopPropagation();">
                            <input type="hidden" name="product_detail_id" value="<%=p.getProductDetail_id()%>">
                            <button type="submit" class="buy-now-button">
                                Mua ngay
                            </button>
                        </form>
                    </div>
                </div>
    <%
            }
        } else {
    %>
        <p>Không tìm thấy sản phẩm nào phù hợp.</p>
    <%
        }
    %>
</div>
   </body>
</html>