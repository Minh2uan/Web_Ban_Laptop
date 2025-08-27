package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import bo.Product_bo;

@WebServlet("/XoaPro_ProDetail_Admin")
public class XoaPro_ProDetail_Admin extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public XoaPro_ProDetail_Admin() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
        	


        	String pdid = request.getParameter("product_detail_id");
        	System.out.println("Raw product_detail_id = " + pdid);

            int productId = Integer.parseInt(request.getParameter("product_id"));
            int productDetailId = Integer.parseInt(request.getParameter("product_detail_id"));
            
            // Gọi BO
            Product_bo bo = new Product_bo();

            boolean deleted = bo.deleteProductDetailAndMaybeProduct(productDetailId,productId);
            if (deleted) {
                // Lưu thông báo thành công vào session
                request.getSession().setAttribute("successMessage", "Xóa sản phẩm thành công!");
            } else {
                request.getSession().setAttribute("errorMessage", "Xóa sản phẩm thất bại hoặc không tồn tại!");
            }

            // Chuyển hướng về trang QuanLySP.jsp (thông qua servlet HienThiSP)
            response.sendRedirect("HienThiSP");


        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("HienThiSP?error=1");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}
