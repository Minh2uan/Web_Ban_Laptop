package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import bo.Product_bo;
import bean.ProductDetail_bean;

/**
 * Servlet implementation class HienThiSP
 */
@WebServlet("/HienThiSP_User")
public class HienThiSP_User extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HienThiSP_User() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("alo alo alo");
		 // Lấy danh sách sản phẩm từ DB
		Product_bo productBO = new Product_bo();
		try {
			for (ProductDetail_bean x : productBO.getAllProducts()) {
				System.out.println("productDetail_id: " + x.getProductDetail_id() +
	            ", product_id: " + x.getProduct_id() +
	            ", sku: " + x.getSku() +
	            ", color: " + x.getColor() +
	            ", config: " + x.getConfig() +
	            ", price: " + x.getPrice() +
	            ", quantity: " + x.getQuantity() +
	            ", imageUrl: " + x.getImageUrl() +
	            ", ProductName: " + x.getProductName() +
	            ", brandName: " + x.getBrandName() +
	            ", productLineName: " + x.getProductLineName());
				System.out.println("aloooooooooooooooooo");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		try {
			List<ProductDetail_bean> list = productBO.getAllProducts();
			
	        // Đặt list vào request
	        request.setAttribute("dsSanPham", list);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

        // Forward sang trang quản lý sản phẩm
        request.getRequestDispatcher("TrangChuUser.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			// TODO Auto-generated method stub
			doGet(request, response);
		}

}
