package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import bean.User_bean;
import bo.User_bo;

@WebServlet("/HienThiUser")
public class HienThiUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public HienThiUser() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Gọi BO để lấy danh sách user
            User_bo userBo = new User_bo();
            List<User_bean> listUsers = userBo.getAllUsers();

            // Gửi sang JSP
            request.setAttribute("ChiTietUser", listUsers);
            request.getRequestDispatcher("QuanLyUser.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Có lỗi xảy ra khi hiển thị user");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
