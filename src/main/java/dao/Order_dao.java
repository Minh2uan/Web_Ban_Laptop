package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import bean.Order_bean;
import bean.OrderDetail_bean;

public class Order_dao {
    ConnectDB_dao db = new ConnectDB_dao();

    // thêm đơn hàng 
    public boolean addOrder(Order_bean orderBean, OrderDetail_bean detailBean) {
        try {
            db.ketnoi();
            Connection conn = db.cn;

            // 1. Kiểm tra user tồn tại
            String checkUserSql = "SELECT User_id FROM [User] WHERE User_id = ?";
            try (PreparedStatement checkPs = conn.prepareStatement(checkUserSql)) {
                checkPs.setInt(1, orderBean.getUser_id());
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("User không tồn tại!");
                        return false;
                    }
                }
            }

            // 2. Insert vào Order
            String insertOrderSql = "INSERT INTO [Order](User_id, order_date,status, total_amount,shipping_address, payment_method) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
            int orderId = -1;
            try (PreparedStatement insertOrderPs = conn.prepareStatement(insertOrderSql,
                    PreparedStatement.RETURN_GENERATED_KEYS)) {

                insertOrderPs.setInt(1, orderBean.getUser_id());
                insertOrderPs.setTimestamp(2, orderBean.getOrder_date());
                insertOrderPs.setInt(3, orderBean.getStatus());
                insertOrderPs.setDouble(4, orderBean.getTotal_amount());
                insertOrderPs.setString(5, orderBean.getShipping_address());
                insertOrderPs.setString(6, orderBean.getPayment_method());
                

                int rows = insertOrderPs.executeUpdate();
                if (rows == 0) {
                    System.out.println("Insert Order thất bại!");
                    return false;
                }

                // Lấy order_id vừa tạo
                try (ResultSet generatedKeys = insertOrderPs.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        orderId = generatedKeys.getInt(1);
                    } else {
                        System.out.println("Không lấy được order_id!");
                        return false;
                    }
                }
            }

            // 3. Insert OrderDetail
            String insertDetailSql = "INSERT INTO [OrderItem](order_id, product_detail_id, quantity, price_each) "
                    + "VALUES (?, ?, ?, ?)";
            try (PreparedStatement insertDetailPs = conn.prepareStatement(insertDetailSql)) {
                insertDetailPs.setInt(1, orderId);
                insertDetailPs.setInt(2, detailBean.getProduct_detail_id());
                insertDetailPs.setInt(3, detailBean.getQuantity());
                insertDetailPs.setDouble(4, detailBean.getPrice_each());

                int rows = insertDetailPs.executeUpdate();
                if (rows == 0) {
                    System.out.println("Insert OrderDetail thất bại!");
                    return false;
                }
            }

            return true; // Thành công

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
