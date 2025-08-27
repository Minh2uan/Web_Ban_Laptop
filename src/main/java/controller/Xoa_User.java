package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import bo.User_bo;

/**
 * Servlet implementation class Xoa_User
 */
@WebServlet("/Xoa_User")
public class Xoa_User extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Xoa_User() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
            int userId = Integer.parseInt(request.getParameter("user_id"));

            User_bo bo = new User_bo();
            boolean success = bo.deleteUserById(userId);

            if (success) {
                request.setAttribute("message", "Xóa user thành công!");
            } else {
                request.setAttribute("messagef", "Xóa user thất bại!");
            }

            // Sau khi xóa thì redirect về danh sách user
            request.getRequestDispatcher("HienThiUser").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Có lỗi xảy ra khi xóa user!");
            request.getRequestDispatcher("QuanLyUser.jsp").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
