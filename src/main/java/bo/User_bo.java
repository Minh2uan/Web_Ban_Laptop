package bo;

import dao.User_dao;

import java.util.List;

import bean.User_bean;
public class User_bo {
	User_dao userDAO = new User_dao();

    	//1. Hàm đăng ký
    	public boolean registerUser(User_bean user) {
    		// Check username tồn tại
    		
    		//if=true (ton tai username -> return false -> thoát hàm
    		//if=false thì khối lệnh trong if bỏ qua chuyển sang check email
    		if (userDAO.isUsernameExists(user.getUserName())) {
    			System.out.println("Username đã tồn tại!");
    			return false; 
    		}

    		// Check email tồn tại
    		if (userDAO.isEmailExists(user.getEmail())) {
    			System.out.println("Email đã tồn tại!");
    			return false;
    		}

        // Nếu hợp lệ thì insert
    		return userDAO.insertUser(user); //return true
    	}
    	
    	//2.Hàm đăng nhập
    	public User_bean login(User_bean user) {
    		return userDAO.login(user);
    	}
    	
    	//3.Hàm hiển thị tất cả user
    	public List<User_bean> getAllUsers() {
            return userDAO.getAllUsers();
        }
    	
    	//4.Hiển thị chi tiết 1 user
    	public User_bean getUserById(int userId) {
            return userDAO.getUserById(userId);
        }
    	
    	//5.Cập nhật thông tin user
    	public boolean updateUser(User_bean user) {
    	    User_dao dao = new User_dao();
    	    return dao.updateUser(user);
    	}
    	
    	//6.Xóa User
    	public boolean deleteUserById(int userId) {
    	    return userDAO.deleteUser(userId);
    	}


    	
}
