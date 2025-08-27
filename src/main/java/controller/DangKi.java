package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import bo.User_bo;
import bean.User_bean;
/**
 * Servlet implementation class DangKi
 */
@WebServlet("/DangKi")
public class DangKi extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DangKi() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("register.jsp").forward(request, response);
	}

	
	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// 1. Đặt encoding để tránh lỗi tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        // 2. Lấy dữ liệu từ form
        
        //tạo 1 object user thuộc user_bean để lấy dữ liệu được nhập từ form
        User_bean user = new User_bean();
        user.setUserName(request.getParameter("username"));
        user.setPassword(request.getParameter("password"));
        user.setFullname(request.getParameter("fullname"));
        user.setEmail(request.getParameter("email"));
        user.setPhone_number(request.getParameter("phone"));
        user.setAddress(request.getParameter("address"));
        
        // 3. Gọi sang tầng BO xử lý
        User_bo userBO = new User_bo();
        boolean check = userBO.registerUser(user);

        // 4. Điều hướng theo kết quả
        if (check) {
            request.setAttribute("msg", "Đăng ký thành công, hãy đăng nhập!");
            request.setAttribute("msgType", "success");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
            request.setAttribute("msg", "Đăng ký thất bại, username hoặc email đã tồn tại!");
            request.setAttribute("msgType", "error");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
