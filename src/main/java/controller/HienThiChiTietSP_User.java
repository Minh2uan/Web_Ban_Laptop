package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import bo.Product_bo;
import bean.ProductDetail_bean;

@WebServlet("/HienThiChiTietSP_User")
public class HienThiChiTietSP_User extends HttpServlet {
    private static final long serialVersionUID = 1L;

    Product_bo productBO = new Product_bo();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy id từ request khi click chỉnh sửa
        String idStr = request.getParameter("product_detail_id");
        if (idStr != null && !idStr.isEmpty()) {
            try {
                int productDetailId = Integer.parseInt(idStr);
                ProductDetail_bean sp = productBO.getProductDetailById(productDetailId);

                if (sp != null) {
                    request.setAttribute("sanPhamChiTiet", sp);
                } else {
                    request.setAttribute("error", "Không tìm thấy sản phẩm!");
                }
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Lỗi khi lấy dữ liệu!");
            }
        }

        // Forward sang JSP hiển thị form
        request.getRequestDispatcher("ChiTietSP_User.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }
}
