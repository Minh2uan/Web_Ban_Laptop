package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import bean.ProductDetail_bean;

public class Product_dao {
    ConnectDB_dao db = new ConnectDB_dao();
    ProductLine_dao productLineDao = new ProductLine_dao();

    public int getProductId(ProductDetail_bean productDetailBean) {
        try {
            db.ketnoi();
            Connection conn = db.cn;

            // Lấy ProductLine_id
            int productLineId = productLineDao.getProductLineId(productDetailBean.getProductLineName(), productDetailBean.getBrandName());
            if (productLineId == -1) return -1;

            // Kiểm tra Product đã tồn tại
            String checkSql = "SELECT product_id FROM [Product] WHERE name = ? AND Product_line_id = ?";
            try (PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
                checkPs.setString(1, productDetailBean.getProductName());
                checkPs.setInt(2, productLineId);
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next()) return rs.getInt("product_id");
                }
            }

            // Chưa tồn tại, insert
            String insertSql = "INSERT INTO [Product] (Product_line_id, Name) VALUES (?, ?)";
            try (PreparedStatement insertPs = conn.prepareStatement(insertSql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
                insertPs.setInt(1, productLineId);
                insertPs.setString(2, productDetailBean.getProductName());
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
