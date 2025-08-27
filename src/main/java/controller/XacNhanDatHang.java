package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import bean.Order_bean;
import bean.User_bean;
import bo.Order_bo;
import bean.OrderDetail_bean;


import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/XacNhanDatHang")
public class XacNhanDatHang extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public XacNhanDatHang() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        try {
            // Lấy user từ session
        	HttpSession session = request.getSession(false);
        	if (session == null) {
        	    response.sendRedirect("login.jsp");
        	    return;
        	}
        	User_bean user = (User_bean) session.getAttribute("userLogin");
        	if (user == null) {
        	    response.sendRedirect("login.jsp");
        	    return;
        	}
        	// In userId ra console để debug
        	System.out.println("DEBUG >>> userId trong session: " + user.getUser_id());

            // Lấy dữ liệu từ form
            String fullName = request.getParameter("fullName");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");
            String paymentMethod = request.getParameter("paymentMethod");

            int productDetailId = Integer.parseInt(request.getParameter("productDetailId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            double totalAmount = Double.parseDouble(request.getParameter("totalAmount"));

            // ⚡ Giá của từng sản phẩm (nên lấy từ DB để tránh user sửa giá trên form)
            double priceEach = totalAmount / quantity;

            // Tạo Order object
            Order_bean order = new Order_bean();
            order.setUser_id(user.getUser_id()); // lấy từ session
            order.setFullname(fullName);
            order.setPhone_number(phone);
            order.setShipping_address(address);
            order.setPayment_method(paymentMethod);
            order.setTotal_amount(totalAmount);
            order.setOrder_date(new Timestamp(System.currentTimeMillis()));
            order.setStatus(0); // mặc định chờ xử lý

            // Tạo OrderDetail object
            OrderDetail_bean item = new OrderDetail_bean();
            item.setProduct_detail_id(productDetailId);
            item.setQuantity(quantity);
            item.setPrice_each(priceEach);

            // Gọi BO để lưu xuống DB
            Order_bo orderBO = new Order_bo();
            boolean success = orderBO.addOrder(order, item);

            if (success) {
                request.setAttribute("message", "Đặt hàng thành công!");
                request.getRequestDispatcher("XacNhanDatHang.jsp").forward(request, response);
            } else {
                request.setAttribute("confirmErrorMessage", "Đặt hàng thất bại. Vui lòng thử lại.");
                request.getRequestDispatcher("Order.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("confirmErrorMessage", "Có lỗi xảy ra: " + e.getMessage());
            request.getRequestDispatcher("Order.jsp").forward(request, response);
        }
    }
}

