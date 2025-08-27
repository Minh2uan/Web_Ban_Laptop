package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductLine_dao {
    ConnectDB_dao db = new ConnectDB_dao();

    // === Version 1: dùng brandId trực tiếp ===
    public int getOrCreateProductLineId(String productLineName, int brandId) {
        try {
            // 1. Kiểm tra tồn tại
            int id = getProductLineId(productLineName, brandId);
            if (id != -1) {
                return id;
            }

            // 2. Nếu chưa có, insert mới
            return insertProductLine(productLineName, brandId);

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    // === Version 2: vẫn hỗ trợ gọi bằng brandName ===
    public int getOrCreateProductLineId(String productLineName, String brandName) {
        Brand_dao brandDao = new Brand_dao();
        try {
            int brandId = brandDao.getBrandId(brandName);
            if (brandId == -1) return -1;
            return getOrCreateProductLineId(productLineName, brandId);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
    public int getProductLineId(String productLineName, String brandName) {
        try {
            Brand_dao brandDao = new Brand_dao();
            int brandId = brandDao.getBrandId(brandName);
            if (brandId == -1) return -1;

            return getProductLineId(productLineName, brandId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    // Lấy productLineId theo tên + brandId
    public int getProductLineId(String productLineName, int brandId) {
        try {
            db.ketnoi();
            Connection conn = db.cn;

            String sql = "SELECT Product_Line_id FROM Product_Line WHERE Name = ? AND Brand_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, productLineName);
            ps.setInt(2, brandId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("Product_Line_id");
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Insert productLine mới
    public int insertProductLine(String productLineName, int brandId) {
        try {
            db.ketnoi();
            Connection conn = db.cn;

            String insertSql = "INSERT INTO [Product_Line] (Brand_id, Name) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertSql, java.sql.Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, brandId);
            ps.setString(2, productLineName);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
