package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import bo.Product_bo;
import bean.ProductDetail_bean;

@WebServlet("/HienThiChiTietSP_Admin")
public class HienThiChiTietSP_Admin extends HttpServlet {
    private static final long serialVersionUID = 1L;

    Product_bo productBO = new Product_bo();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy id từ request khi click chỉnh sửa để hiển thị ra chi tiết sản phẩm khi chưa chỉnh sửa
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
        request.getRequestDispatcher("ChiTietSP_Admin.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Nhận dữ liệu cập nhật từ form
        try {
            int productDetailId = Integer.parseInt(request.getParameter("product_detail_id"));
            String color = request.getParameter("color");
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            String config = request.getParameter("config");
            double price = Double.parseDouble(request.getParameter("price"));
            String imageUrl = request.getParameter("image_url");

            ProductDetail_bean sp = new ProductDetail_bean();
            sp.setProductDetail_id(productDetailId);
            sp.setQuantity(quantity);
            sp.setColor(color);
            sp.setConfig(config);
            sp.setPrice(price);
            sp.setImageUrl(imageUrl);

            boolean success = productBO.updateProductDetail(sp);

            if (success) {
                request.setAttribute("message", "Cập nhật thành công!");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
            }

            // Sau khi cập nhật xong, load lại dữ liệu mới
            ProductDetail_bean updated = productBO.getProductDetailById(productDetailId);
            request.setAttribute("sanPhamChiTiet", updated);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra khi cập nhật!");
        }

        // Quay lại form
        request.getRequestDispatcher("ChiTietSP_Admin.jsp").forward(request, response);
    }
}
