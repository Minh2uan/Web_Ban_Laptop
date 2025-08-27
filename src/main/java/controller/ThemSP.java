package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import bean.ProductDetail_bean;
import bo.Product_bo;
/**
 * Servlet implementation class ThemSP
 */
@WebServlet("/ThemSP")
public class ThemSP extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThemSP() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("login.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// 1. Đặt encoding để tránh lỗi tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        //lấy dữ liệu từ form
        ProductDetail_bean productDetailBean = new ProductDetail_bean();
        Product_bo productBO = new Product_bo();
        productDetailBean.setSku(request.getParameter("sku"));
        productDetailBean.setColor(request.getParameter("color"));
        productDetailBean.setConfig(request.getParameter("config"));
        productDetailBean.setPrice(Double.parseDouble(request.getParameter("price")));
        productDetailBean.setQuantity(Integer.parseInt(request.getParameter("quantity")));
        productDetailBean.setImageUrl(request.getParameter("image"));
        productDetailBean.setProductName(request.getParameter("productName"));  // Gán brandName từ form
        productDetailBean.setBrandName(request.getParameter("TenSP"));  // Gán brandName từ form
        productDetailBean.setProductLineName(request.getParameter("DongSP"));  // Gán productLineName từ form
        
     // Kiểm tra dữ liệu hợp lệ trước khi gọi BO
        if (productDetailBean.getSku() == null || productDetailBean.getColor() == null ||
                productDetailBean.getConfig() == null || productDetailBean.getPrice() <= 0 || 
                productDetailBean.getQuantity() <= 0 || productDetailBean.getImageUrl() == null) {
                request.setAttribute("message", "Thông tin chi tiết sản phẩm không hợp lệ. Vui lòng kiểm tra lại.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("ThemSP.jsp");
                dispatcher.forward(request, response);
                return;
            }
        
     // Gọi ProductBO để thêm chi tiết sản phẩm
        boolean success = productBO.addFullProduct(productDetailBean);

        // Lưu thông báo vào request
        if (success) {
            request.getSession().setAttribute("successMessage", "Thêm sản phẩm thành công!"); //lưu thông báo sc vào session
            response.sendRedirect("HienThiSP");
        } else {
            request.setAttribute("message", "Lỗi khi thêm sản phẩm. Vui lòng kiểm tra lại!");
            request.getRequestDispatcher("ThemSP.jsp").forward(request, response);
        }
	}

}
