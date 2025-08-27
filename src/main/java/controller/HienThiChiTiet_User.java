package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import bean.User_bean;
import bo.User_bo;

/**
 * Servlet implementation class HienThiChiTiet_User
 */
@WebServlet("/HienThiChiTiet_User")
public class HienThiChiTiet_User extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HienThiChiTiet_User() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			// 1. Lấy userId từ request (ví dụ: ?userId=5)
			String idStr = request.getParameter("user_id");
			System.out.println(idStr);
			if (idStr != null) {
				int userId = Integer.parseInt(idStr);

				// 2. Gọi BO
				User_bo userBo = new User_bo();
				User_bean user = userBo.getUserById(userId);

				// 3. Gửi qua JSP
				request.setAttribute("ChiTietUser", user);
				request.getRequestDispatcher("ChiTietUser.jsp").forward(request, response);
			} else {
				response.getWriter().println("Thiếu userId!");
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("Lỗi: " + e.getMessage());
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
	        request.setCharacterEncoding("UTF-8");

	        // 1. Lấy dữ liệu từ form
	        int userId = Integer.parseInt(request.getParameter("User_id"));
	        String username = request.getParameter("TenDN");
	        String fullname = request.getParameter("TenKH");
	        String password = request.getParameter("Pass");
	        String email = request.getParameter("email");
	        String phone = request.getParameter("SĐT");
	        String address = request.getParameter("Address");
	        String roleStr = request.getParameter("role");
	        
	        int role = roleStr.equalsIgnoreCase("Admin") ? 0 : 1;

	        // 2. Gọi BO để update
	        User_bo userBo = new User_bo();
	        boolean updated = userBo.updateUser(new User_bean(userId, username, password, fullname, email, phone, address, role));

	        // 3. Sau khi update xong thì load lại chi tiết user
	        if (updated) {
	            User_bean user = userBo.getUserById(userId);
	            
	            request.setAttribute("ChiTietUser", user);
	            request.setAttribute("msg", "Cập nhật thành công!");
	        
	        } else {
	            request.setAttribute("msgf", "Cập nhật thất bại!");
	        }

	        // Forward về lại trang chi tiết
	        request.getRequestDispatcher("ChiTietUser.jsp").forward(request, response);

	    } catch (Exception e) {
	        e.printStackTrace();
	        response.getWriter().println("Lỗi: " + e.getMessage());
	    }
	}

}
