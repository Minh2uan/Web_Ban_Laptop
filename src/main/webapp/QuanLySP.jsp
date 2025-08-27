<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.List" %>
<%@ page import="bean.ProductDetail_bean" %>
<%@ page import="java.text.DecimalFormat" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản lý sản phẩm - Admin</title>
    <link rel="stylesheet" href="css/QuanLySP_style.css">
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
            <h2>Quản lý sản phẩm</h2>
            
            <!-- Nút chức năng -->
            <div class="action-buttons">
                <button class="btn btn-primary" onclick="window.location.href='ThemSP.jsp'">➕ Thêm mới sản phẩm</button>
            </div>
            
            <!-- Thông báo thêm sản phẩm thành công -->
			<% 
    			String successMessage = (String) session.getAttribute("successMessage");
    			if (successMessage != null) {
			%>
    			<div style="padding:10px; border-radius:5px; margin-bottom:15px;
                	background-color:#d4edda;
                	color:#155724;
                	border:1px solid #c3e6cb;">
        	<%= successMessage %>
    	</div>
			<% 
        		session.removeAttribute("successMessage"); // xóa sau khi hiển thị
    		} 
			%>
		
			<!-- Thông báo Xóa sản phẩm thành công -->
			<% 
    			String successmessage = (String) session.getAttribute("successMessage");
    			String errormessage = (String) session.getAttribute("errorMessage");
    			if (successmessage != null) {
			%>
    			<div style="padding:10px; border-radius:5px; margin-bottom:15px;
                	background-color:#d4edda;
                	color:#155724;
                	border:1px solid #c3e6cb;">
        	<%= successmessage %>
    			</div>
			<% 
        		session.removeAttribute("successmessage");
    			} else if (errormessage != null) { 
			%>
    		<div style="padding:10px; border-radius:5px; margin-bottom:15px;
                background-color:#f8d7da;
                color:#721c24;
                border:1px solid #f5c6cb;">
        	<%= errormessage %>
    		</div>
			<% 
        	session.removeAttribute("errormessage");
    		} 
			%>
            <!-- Bảng sản phẩm -->
            <table class="table">
            
    <thead>
        <tr>
        	<th>Ảnh</th>
        	<th>Mã sản phẩm</th>
        	<th>SKU</th>
        	<th>Tên sản phẩm</th>
            <th>Màu</th>
            <th>Cấu hình</th>
            <th>Số lượng</th>
            <th>Giá bán</th>
            <th>Thao tác</th>
        </tr>
    </thead>
    <tbody>
    
    <%
    	List<ProductDetail_bean> list = (List<ProductDetail_bean>) request.getAttribute("dsSanPham");
	%>
	<%
    	if (list != null) {
        	for (ProductDetail_bean p : list) {
	%>
    <tr>
        <td><img src="img/<%=p.getImageUrl()%>" width="60" height="60"/></td>
        <td><%=p.getProductDetail_id()%></td>
        <td><%=p.getSku()%></td>
        <td><%=p.getProductName()%></td>
        <td><%=p.getColor()%></td>
        <td><%=p.getConfig()%></td>
        <td><%=p.getQuantity()%></td>
        
        <!-- định dạng lại số -->
        <%
    		DecimalFormat df = new DecimalFormat("#,###");
		%>
			<td><%= df.format(p.getPrice()) %> VND</td>
        <!-- Nút chỉnh sửa -->
        <td>
        
        <!-- HienThiChiTietSP_Admin : servelet -->
    	<a href="HienThiChiTietSP_Admin?product_detail_id=<%= p.getProductDetail_id() %>" 
   			class="btn-action edit-btn" 
   			title="Chi tiết và Chỉnh sửa">✏️</a>
   			
   			
    	
    	<a href="XoaPro_ProDetail_Admin?product_id=<%=p.getProduct_id()%>&product_detail_id=<%=p.getProductDetail_id()%>"
   class="btn-action delete-btn" title="Xóa"
   onclick="return confirm('Bạn có chắc chắn muốn xóa sản phẩm này?');">🗑️</a>

		</td>
    </tr>
	<%
        }   
    }       
%>
</tbody>

</table>
        </div>
    </div>
</body>
</html>
