package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Brand_dao {
    ConnectDB_dao db = new ConnectDB_dao();

    // Lấy brandId, nếu chưa có thì insert mới
    
    //String brandName được truyền từ BO xuống
    public int getBrandId(String brandName) {
        try {
            db.ketnoi();
            Connection conn = db.cn;

            // Kiểm tra brand tồn tại
            String sql = "SELECT Brand_id FROM [Brand] WHERE Name = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, brandName);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return rs.getInt("Brand_id");
                }
            }

            // Nếu chưa có, insert brand mới
            String insertSql = "INSERT INTO [Brand] (Name) VALUES (?)";
            try (PreparedStatement insertPs = conn.prepareStatement(insertSql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
                insertPs.setString(1, brandName);
                insertPs.executeUpdate();
                try (ResultSet generatedKeys = insertPs.getGeneratedKeys()) {
                    if (generatedKeys.next()) return generatedKeys.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
