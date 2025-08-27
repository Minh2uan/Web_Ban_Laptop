package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import bean.ProductDetail_bean;
import bo.Product_bo;

/**
 * Servlet implementation class TimKiemSP_User
 */
@WebServlet("/TimKiemSP_User")
public class TimKiemSP_User extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TimKiemSP_User() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// Đảm bảo không bị lỗi tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Lấy keyword từ input search hoặc từ button brand
        String keyword = request.getParameter("query");   // ô tìm kiếm
        if (keyword == null || keyword.trim().isEmpty()) {
            keyword = request.getParameter("product");   // nút bấm Macbook/Lenovo/Dell
        }

        if (keyword == null) {
            keyword = ""; // tránh null
        }

        try {
            // Gọi BO để lấy kết quả tìm kiếm
            Product_bo bo = new Product_bo();
            List<ProductDetail_bean> list = bo.searchProducts(keyword);

            // Debug in ra console
            System.out.println("Kết quả tìm kiếm cho: " + keyword);
            System.out.println("Số sản phẩm: " + list.size());

            // Gửi dữ liệu sang JSP
            request.setAttribute("products", list);
            request.setAttribute("keyword", keyword);

            // Forward đến trang kết quả
            request.getRequestDispatcher("TimKiem.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Đã xảy ra lỗi khi tìm kiếm sản phẩm!");
            request.getRequestDispatcher("TimKiem.jsp").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// Đảm bảo không bị lỗi tiếng Việt
	    request.setCharacterEncoding("UTF-8");
	    response.setCharacterEncoding("UTF-8");

	    // Lấy keyword từ input của form
	    String keyword = request.getParameter("query");

	    try {
	        // Gọi BO để lấy kết quả tìm kiếm
	        Product_bo bo = new Product_bo();
	        List<ProductDetail_bean> list = bo.searchProducts(keyword);
	        
	        System.out.println(list);
	        // Gửi kết quả sang JSP
	        request.setAttribute("products", list);
	        request.setAttribute("keyword", keyword);

	        // Chuyển hướng đến trang hiển thị kết quả
	        request.getRequestDispatcher("TimKiem.jsp").forward(request, response);
	    } catch (Exception e) {
	        e.printStackTrace();
	        request.setAttribute("error", "Đã xảy ra lỗi khi tìm kiếm sản phẩm!");
	        request.getRequestDispatcher("TimKiem.jsp").forward(request, response);
	    }
	}

}
