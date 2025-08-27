package dao;

public class testdb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
            // Tạo đối tượng ConnectDB_dao
            ConnectDB_dao kn = new ConnectDB_dao();
            kn.ketnoi();  // Gọi hàm kết nối
            
            if (kn.cn != null) {
                System.out.println("Kết nối thành công tới CSDL!");
            } else {
                System.out.println("Kết nối thất bại!");
            }
        } catch (Exception e) {
        	System.out.println("Lỗi kết nối CSDL: " + e.getMessage());
            e.printStackTrace();
        }
	}

}
