package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import bean.ProductDetail_bean;
import bean.User_bean;
import dao.ProductDetail_dao;
import dao.User_dao;

/**
 * Servlet implementation class DatHang
 */
@WebServlet("/DatHang")
public class DatHang extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DatHang() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    // Lấy session hiện tại, KHÔNG tạo mới
	    HttpSession session = request.getSession(false);

	    // Nếu chưa có session -> chuyển hướng login
	    if (session == null) {
	        response.sendRedirect("Login.jsp");
	        return;
	    }

	    // Lấy thông tin user từ session
	    User_bean user = (User_bean) session.getAttribute("userLogin");

	    // Nếu chưa login -> chuyển hướng login
	    if (user == null) {
	        response.sendRedirect("Login.jsp");
	        return;
	    }

	    // Kiểm tra user trong DB có tồn tại không
	    User_dao daoU = new User_dao();
	    boolean isValid = daoU.isUsernameExists(user.getUserName());

	    if (!isValid) {
	        session.invalidate(); // clear session vì user không hợp lệ
	        response.sendRedirect("Login.jsp");
	        return;
	    }

	    try {
	        // Lấy id sản phẩm từ request
	        int productDetailId = Integer.parseInt(request.getParameter("product_detail_id"));
	        int quantity = 1; // mặc định khi bấm mua ngay là 1

	        // Lấy chi tiết sản phẩm từ DB
	        ProductDetail_dao dao = new ProductDetail_dao();
	        ProductDetail_bean pd = dao.getProductDetailById(productDetailId);

	        if (pd == null) {
	            request.setAttribute("orderErrorMessage", "Sản phẩm không tồn tại.");
	            request.getRequestDispatcher("Order.jsp").forward(request, response);
	            return;
	        }

	        // Tính tổng tiền
	        double totalAmount = pd.getPrice() * quantity;

	        // Gửi dữ liệu sang Order.jsp
	        request.setAttribute("product", pd);
	        request.setAttribute("user", user);
	        request.setAttribute("quantity", quantity);
	        request.setAttribute("totalAmount", totalAmount);

	        request.getRequestDispatcher("Order.jsp").forward(request, response);

	    } catch (NumberFormatException e) {
	        // Nếu product_detail_id không hợp lệ
	        request.setAttribute("orderErrorMessage", "ID sản phẩm không hợp lệ.");
	        request.getRequestDispatcher("Order.jsp").forward(request, response);
	    }
	}


}
