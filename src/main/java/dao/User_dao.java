package dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.User_bean;

public class User_dao {
	
	//ket noi db
	ConnectDB_dao db = new ConnectDB_dao();
	
	/*1.Đăng kí*/
    // kiểm tra username tồn tại chưa
    public boolean isUsernameExists(String username) {
        try {
            db.ketnoi(); // mở kết nối
            Connection conn = db.cn;

            String sql = "SELECT username FROM [User] WHERE username = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username); //lấy data username trong bean để làm đk select

            ResultSet rs = ps.executeQuery();
            return rs.next(); // true nếu có dữ liệu, false nếu không
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // kiểm tra email tồn tại chưa
    public boolean isEmailExists(String email) {
        try {
            db.ketnoi();
            Connection conn = db.cn;

            String sql = "SELECT email FROM [User] WHERE email = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    //thêm mới user
    public boolean insertUser(User_bean user) {
    	try {
    		db.ketnoi();
    		Connection conn = db.cn;
    		String sql = "INSERT INTO [User](Username, Password, full_name, email, phone_number, Address, role) "
    				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
    		PreparedStatement ps = conn.prepareStatement(sql);
    			ps.setString(1, user.getUserName());
    			ps.setString(2, user.getPassword());
    			ps.setString(3, user.getFullname());
    			ps.setString(4, user.getEmail());
    			ps.setString(5, user.getPhone_number());
    			ps.setString(6, user.getAddress());
    			ps.setInt(7, 1); // mặc định role = 1 (user)

    			int rows = ps.executeUpdate();
    			return rows > 0; // true nếu thêm thành công
    	} catch (Exception e) {
    		e.printStackTrace();
    	}
    	return false;
    }
    
    //2.Đăng nhập: kết quả trả về là 1 user (chứa ttin user)
     public User_bean login(User_bean user) {
    	 try {
    		db.ketnoi();
     		Connection conn = db.cn;
     		
     		String sql = "SELECT * FROM [User] WHERE (username = ? OR email = ?) AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            //sử dụng db từ form được set trong username và password ở file dangnhap.java (controller) để làm điều kiện
            ps.setString(1, user.getUserName());
            ps.setString(2, user.getUserName());
            ps.setString(3, user.getPassword());
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
            	//nếu select có thì tạo 1 object thuộc user bean để chứa data lấy từ db ra -> lưu các thông tin của user trong session
            	User_bean u = new User_bean();
            	u.setUser_id(rs.getInt("User_id"));
            	u.setUserName(rs.getString("Username"));
            	u.setPassword(rs.getString("Password"));
            	u.setFullname(rs.getString("full_name"));
            	u.setEmail(rs.getString("email"));
            	u.setPhone_number(rs.getString("phone_number"));
            	u.setAddress(rs.getString("address"));
            	u.setRole(rs.getInt("role"));
            	return u;
            }
		} catch (Exception e) {
			// TODO: handle exception
		}
    	 return null;
     }
     
     //Lấy thông tin của tất cả user để hiển thị
     public List<User_bean> getAllUsers() {
    	    List<User_bean> list = new ArrayList<>();

    	    String sql = "SELECT User_id, Username,Password, full_name, email, phone_number, Address,role FROM [User]";

    	    try {
    	        db.ketnoi();
    	        Connection conn = db.cn;
    	        try (PreparedStatement ps = conn.prepareStatement(sql);
    	             ResultSet rs = ps.executeQuery()) {

    	            while (rs.next()) {
    	                User_bean user = new User_bean();

    	                user.setUser_id(rs.getInt("User_id"));
    	                user.setUserName(rs.getString("Username"));
    	                user.setPassword(rs.getString("Password"));
    	                user.setFullname(rs.getString("full_name"));
    	                user.setEmail(rs.getString("email"));
    	                user.setPhone_number(rs.getString("phone_number"));
    	                user.setAddress(rs.getString("Address"));
    	                user.setRole(rs.getInt("Role"));

    	                list.add(user);
    	            }
    	        }
    	    } catch (Exception e) {
    	        System.err.println("Lỗi khi lấy danh sách user: " + e.getMessage());
    	        e.printStackTrace();
    	    }

    	    return list;
    	}

     
     // Lấy thông tin chi tiết 1 user theo user_id
     public User_bean getUserById(int userId) {
         User_bean user = new User_bean();

         String sql = "SELECT User_id, Username, Password, full_name, email, phone_number, Address, role "
                    + "FROM [User] WHERE User_id = ?";

         try {
             db.ketnoi();
             Connection conn = db.cn;

             try (PreparedStatement ps = conn.prepareStatement(sql)) {
                 ps.setInt(1, userId);   

                 ResultSet rs = ps.executeQuery();

                 if (rs.next()) {
                     user = new User_bean();
                     user.setUser_id(rs.getInt("User_id"));
                     user.setUserName(rs.getString("Username"));
                     user.setPassword(rs.getString("Password"));
                     user.setFullname(rs.getString("full_name"));
                     user.setEmail(rs.getString("email"));
                     user.setPhone_number(rs.getString("phone_number"));
                     user.setAddress(rs.getString("Address"));
                     user.setRole(rs.getInt("role"));
                 }
             }
         } catch (Exception e) {
             System.err.println("Lỗi khi lấy chi tiết user: " + e.getMessage());
             e.printStackTrace();
         }

         return user;   // trả về 1 user (hoặc null nếu không tìm thấy)
     }
     
  // Cập nhật thông tin User
     public boolean updateUser(User_bean user) {
         String sql = "UPDATE [User] SET " +
                      "Username = ?, " +
                      "Password = ?, " +
                      "full_name = ?, " +
                      "email = ?, " +
                      "phone_number = ?, " +
                      "Address = ?, " +
                      "role = ? " +
                      "WHERE user_id = ?";

         try {
             db.ketnoi();
             Connection conn = db.cn;

             try (PreparedStatement ps = conn.prepareStatement(sql)) {
                 ps.setString(1, user.getUserName());
                 ps.setString(2, user.getPassword());
                 ps.setString(3, user.getFullname());
                 ps.setString(4, user.getEmail());
                 ps.setString(5, user.getPhone_number());
                 ps.setString(6, user.getAddress());
                 ps.setInt(7, user.getRole());
                 ps.setInt(8, user.getUser_id());

                 int rowsAffected = ps.executeUpdate();
                 return rowsAffected > 0; // Trả về true nếu update thành công
             }

         } catch (Exception e) {
             System.err.println("Lỗi khi cập nhật user: " + e.getMessage());
             e.printStackTrace();
         }
         return false;
     }

     //Xóa user
     public boolean deleteUser(int userId) {
    	    
    	 	boolean result = false;
    	    String sql = "DELETE FROM [User] WHERE user_id = ?";
    	    
    	    Connection conn = null;
    	    PreparedStatement ps = null;

    	    try {
    	        db.ketnoi();  // mở kết nối
    	        conn = db.cn;

    	        ps = conn.prepareStatement(sql);
    	        ps.setInt(1, userId);

    	        int rows = ps.executeUpdate();
    	        if (rows > 0) {
    	            result = true;  // xóa thành công
    	        }
    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    } finally {
    	        try {
    	            if (ps != null) ps.close();
    	            if (conn != null) conn.close();
    	        } catch (Exception e) {
    	            e.printStackTrace();
    	        }
    	    }

    	    return result;
    	}



    
    

}
