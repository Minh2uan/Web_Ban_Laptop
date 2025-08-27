<%@page import="bean.User_bean"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản lý người dùng - Admin</title>
    <link rel="stylesheet" href="css/QuanLyUser_style.css">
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
            <a href="HienThiSP" class="sidebar-btn">📦 Quản lý sản phẩm</a>
            <a href="HienThiUser" class="sidebar-btn">👤 Quản lý tài khoản</a>
            <a href="OrderManageServlet" class="sidebar-btn">📄 Quản lý đơn hàng</a>
            <a href="StatisticServlet" class="sidebar-btn">📊 Thống kê</a>
        </div>

        <!-- MAIN CONTENT AREA -->
        <div class="main-content">
            <h2>Quản lý người dùng</h2>
			
			<!-- Thông báo Xóa user thành công -->
		<% 
    		String message = (String) request.getAttribute("message");
    		String messagef = (String) request.getAttribute("messagef");
    		if (message != null) {
		%>
    		<div style="padding:10px; border-radius:5px; margin-bottom:15px;
                background-color:#d4edda; color:#155724;">
        <%= message %>
    		</div>
		<% 
    		} else if (messagef != null) { 
		%>
    		<div style="padding:10px; border-radius:5px; margin-bottom:15px;
                background-color:#f8d7da; color:#721c24;">
        <%= messagef %>
    		</div>
		<% } %>
            <!-- Table of Users -->
            <table>
                <thead>
                    <tr>
                        <th>MKH</th>
                        <th>Tên Đăng Nhập</th>
                        <th>Tên Khách Hàng</th>
                        <th>Mật Khẩu</th>
                        <th>Email</th>
                        <th>SĐT</th>
                        <th>Địa Chỉ</th>
                        <th>Vai Trò</th>
                        <th>Thao tác</th>
                    </tr>
                </thead>
                <tbody>
	<%
    	List<User_bean> list = (List<User_bean>) request.getAttribute("ChiTietUser");
    	if (list != null) {
        	for (User_bean u : list) {
	%>
    <tr>
        <td><%=u.getUser_id()%></td>
        <td><%=u.getUserName()%></td>
        <td><%=u.getFullname()%></td>
        <td><%=u.getPassword()%></td>
        <td><%=u.getEmail()%></td>
        <td><%=u.getPhone_number()%></td>
        <td><%=u.getAddress()%></td>
        <td><%=(u.getRole() == 0) ? "Admin" : "User"%></td>
        <td>
            <!-- Edit User Link -->
            <a href="HienThiChiTiet_User?user_id=<%=u.getUser_id()%>" class="icon-btn icon-eye">
                <i class="fas fa-pencil-alt"></i>
            </a>
            <!-- Delete User Link -->
            <a href="Xoa_User?user_id=<%=u.getUser_id()%>" 
               onclick="return confirm('Bạn có chắc muốn xóa không?');"
               class="icon-btn icon-delete">
                <i class="fas fa-trash-alt"></i>
            </a>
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
