package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


import java.io.IOException;



import bean.User_bean;

import bo.User_bo;
/**
 * Servlet implementation class DangNhap
 */
@WebServlet("/DangNhap")
public class DangNhap extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DangNhap() {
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
        
        //lấy dữ liệu từ form, tạo 1 object thuoc userbean
        User_bean user = new User_bean();
        user.setUserName(request.getParameter("usernameOrEmail"));
        user.setPassword(request.getParameter("password"));
        
        //gọi bo để xử lý
        User_bo userBo = new User_bo();
        User_bean loginUser = userBo.login(user); //userBo.login-> trả về là 1 user or null, cần tạo 1 object thuộc bean để hứng kq trả về
        
        if(loginUser != null) {
        	
        	//login thành công -> lưu session
        	HttpSession session = request.getSession();
            session.setAttribute("userLogin", loginUser); //lưu user (chứa ttin user) thuoc bean vào session
            
            //phân quyền
            if(loginUser.getRole() == 0) {
                response.sendRedirect("TrangChuAdmin.jsp");
            } else {
                request.getRequestDispatcher("HienThiSP_User").forward(request, response);
            }
        } else {
        	// login fail → báo lỗi
            request.setAttribute("msg", "Sai tài khoản hoặc mật khẩu!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
        

	}

}
