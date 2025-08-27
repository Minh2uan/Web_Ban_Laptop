package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.ProductDetail_bean;

public class ProductDetail_dao {
	ConnectDB_dao db = new ConnectDB_dao();

	public boolean addProductDetail(ProductDetail_bean productDetailBean) {
		try {
			db.ketnoi();
			Connection conn = db.cn;

			// Kiểm tra product tồn tại
			String checkSql = "SELECT product_id FROM [Product] WHERE product_id = ?";

			try (PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
				checkPs.setInt(1, productDetailBean.getProduct_id());
				try (ResultSet rs = checkPs.executeQuery()) {
					if (!rs.next()) {
						System.out.println("Sản phẩm không tồn tại!");
						return false;
					}
				}
			}

			// Insert chi tiết
			String insertSql = "INSERT INTO ProductDetail (product_id, SKU, color, Configuration, price, quantity_in_stock, image_url) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
			try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
				insertPs.setInt(1, productDetailBean.getProduct_id());
				insertPs.setString(2, productDetailBean.getSku());
				insertPs.setString(3, productDetailBean.getColor());
				insertPs.setString(4, productDetailBean.getConfig());
				insertPs.setDouble(5, productDetailBean.getPrice());
				insertPs.setInt(6, productDetailBean.getQuantity());
				insertPs.setString(7, productDetailBean.getImageUrl());
				int rowsAffected = insertPs.executeUpdate();
				return rowsAffected > 0;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	// Lấy thong tin tất cả sản phẩm để hiển thị
	public List<ProductDetail_bean> getAllProducts() {
		List<ProductDetail_bean> list = new ArrayList<>();

		String sql = "SELECT TOP 100" + "product_detail_id," + "p.product_id AS product_id," + "pd.SKU, " + "pd.color, "
				+ "pd.Configuration, " + "pd.price, " + "pd.quantity_in_stock, " + "pd.image_url,  "
				+ "p.Name AS ProductName, " + "b.Name AS BrandName, " + "pl.Name AS ProductLineName " + "FROM "
				+ "[ProductDetail] pd " + "JOIN [Product] p ON pd.product_id = p.product_id "
				+ "JOIN [Product_Line] pl ON p.Product_line_id = pl.Product_line_id "
				+ "JOIN [Brand] b ON pl.Brand_id = b.Brand_id";

		try {
			db.ketnoi();
			Connection conn = db.cn;
			try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

				
				while (rs.next()) {
					ProductDetail_bean pd = new ProductDetail_bean();

					pd.setProductDetail_id(rs.getInt("product_detail_id"));
					pd.setProduct_id(rs.getInt("product_id"));
					pd.setSku(rs.getString("SKU"));
					pd.setColor(rs.getString("color"));
					pd.setConfig(rs.getString("Configuration"));
					pd.setPrice(rs.getDouble("price"));
					pd.setQuantity(rs.getInt("quantity_in_stock"));
					pd.setImageUrl(rs.getString("image_url"));
					pd.setProductName(rs.getString("ProductName"));
					pd.setBrandName(rs.getString("BrandName"));
					pd.setProductLineName(rs.getString("ProductLineName"));

					list.add(pd);
				}
			}
		} catch (Exception e) {
			System.err.println("Lỗi khi lấy sản phẩm: " + e.getMessage());
			e.printStackTrace();
		}

		return list;
	}
	
	// Lấy chi tiết sản phẩm theo product_detail_id
	public ProductDetail_bean getProductDetailById(int productDetailId) {
	    String sql = "SELECT pd.product_detail_id, " +
	                 "       p.product_id AS product_id, " +
	                 "       pd.SKU, " +
	                 "       pd.color, " +
	                 "       pd.Configuration, " +
	                 "       pd.price, " +
	                 "       pd.quantity_in_stock, " +
	                 "       pd.image_url, " +
	                 "       p.Name AS ProductName, " +
	                 "       b.Name AS BrandName, " +
	                 "       pl.Name AS ProductLineName " +
	                 "FROM [ProductDetail] pd " +
	                 "JOIN [Product] p ON pd.product_id = p.product_id " +
	                 "JOIN [Product_Line] pl ON p.Product_line_id = pl.Product_line_id " +
	                 "JOIN [Brand] b ON pl.Brand_id = b.Brand_id " +
	                 "WHERE pd.product_detail_id = ?";

	    try {
	        db.ketnoi();
	        Connection conn = db.cn;

	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, productDetailId);

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    ProductDetail_bean pd = new ProductDetail_bean();

	                    pd.setProductDetail_id(rs.getInt("product_detail_id"));
	                    pd.setProduct_id(rs.getInt("product_id"));
	                    pd.setSku(rs.getString("SKU"));
	                    pd.setColor(rs.getString("color"));
	                    pd.setConfig(rs.getString("Configuration"));
	                    pd.setPrice(rs.getDouble("price"));
	                    pd.setQuantity(rs.getInt("quantity_in_stock"));
	                    pd.setImageUrl(rs.getString("image_url"));
	                    pd.setProductName(rs.getString("ProductName"));
	                    pd.setBrandName(rs.getString("BrandName"));
	                    pd.setProductLineName(rs.getString("ProductLineName"));

	                    return pd; // chỉ có 1 sản phẩm
	                }
	            }
	        }
	    } catch (Exception e) {
	        System.err.println("Lỗi khi lấy chi tiết sản phẩm: " + e.getMessage());
	        e.printStackTrace();
	    }

	    return null; // nếu không tìm thấy
	}
	
	// Cập nhật chi tiết sản phẩm
	public boolean updateProductDetail(ProductDetail_bean productDetailBean) {
	    String sql = "UPDATE [ProductDetail] " +
	                 "SET color = ?, " +
	                 "    Configuration = ?, " +
	                 "    price = ?, " +
	                 "    quantity_in_stock = ?, " +
	                 "    image_url = ? " +
	                 "WHERE product_detail_id = ?";

	    try {
	        db.ketnoi();
	        Connection conn = db.cn;

	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setString(1, productDetailBean.getColor());
	            ps.setString(2, productDetailBean.getConfig());
	            ps.setDouble(3, productDetailBean.getPrice());
	            ps.setInt(4, productDetailBean.getQuantity());
	            ps.setString(5, productDetailBean.getImageUrl());
	            ps.setInt(6, productDetailBean.getProductDetail_id());

	            int rowsAffected = ps.executeUpdate();
	            return rowsAffected > 0;
	        }
	    } catch (Exception e) {
	        System.err.println("Lỗi khi cập nhật sản phẩm: " + e.getMessage());
	        e.printStackTrace();
	    }

	    return false;
	}
	
	// Xóa ProductDetail và Product theo productDetailId và productId
	
	
	public boolean deleteProductDetailAndMaybeProduct(int productDetailId, int productId) {
	    String sqlDeleteDetail = "DELETE FROM [ProductDetail] WHERE product_detail_id = ?";
	    String sqlCheckRemaining = "SELECT COUNT(*) FROM [ProductDetail] WHERE product_id = ?";
	    String sqlDeleteProduct = "DELETE FROM [Product] WHERE product_id = ?";

	    try {
	        db.ketnoi();
	        Connection conn = db.cn;

	        // 1. Xóa product_detail
	        try (PreparedStatement psDetail = conn.prepareStatement(sqlDeleteDetail)) {
	            psDetail.setInt(1, productDetailId);
	            int rowsDetail = psDetail.executeUpdate();

	            if (rowsDetail > 0) { //xóa được productdetail -> xóa được product
	                // 2. Kiểm tra còn bao nhiêu product_detail khác
	                try (PreparedStatement psCheck = conn.prepareStatement(sqlCheckRemaining)) {
	                    psCheck.setInt(1, productId);
	                    ResultSet rs = psCheck.executeQuery();
	                    if (rs.next()) {
	                        int count = rs.getInt(1);
	                        if (count == 0) {
	                            // 3. Nếu không còn thì xóa luôn product
	                            try (PreparedStatement psProduct = conn.prepareStatement(sqlDeleteProduct)) {
	                                psProduct.setInt(1, productId);
	                                psProduct.executeUpdate();
	                            }
	                        }
	                    }
	                }
	                return true; // coi như xóa thành công (chi tiết hoặc cả product)
	            }
	        }
	    } catch (Exception e) {
	        System.err.println("Lỗi khi xóa sản phẩm hoặc chi tiết: " + e.getMessage());
	        e.printStackTrace();
	    }
	    return false;
	}


	
	// Tìm kiếm sản phẩm theo BrandName, ProductLineName hoặc ProductName
	public List<ProductDetail_bean> searchProducts(String keyword) {
	    List<ProductDetail_bean> list = new ArrayList<>();

	    String sql = "SELECT * " +
	    		"FROM [ProductDetail] pd "+
	    		"JOIN [Product] p ON pd.product_id = p.product_id "+
	    		"JOIN [Product_Line] pl ON p.Product_line_id = pl.Product_line_id "+
	    		"JOIN [Brand] b ON pl.brand_id = b.brand_id "+
	    		"WHERE pl.name LIKE ? "+
	    			"OR p.name LIKE ? "+
	    			"OR b.name LIKE ?";
	    try {
	        db.ketnoi();
	        Connection conn = db.cn;
	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	            String likeKey = "%" + keyword + "%";
	            ps.setString(1, likeKey); // product name
	            ps.setString(2, likeKey); // brand name
	            ps.setString(3, likeKey); // product line name

	            try (ResultSet rs = ps.executeQuery()) {
	                while (rs.next()) {
	                    ProductDetail_bean pd = new ProductDetail_bean();

	                    pd.setProductDetail_id(rs.getInt("product_detail_id"));
	                    pd.setProduct_id(rs.getInt("product_id"));
	                    pd.setSku(rs.getString("SKU"));
	                    pd.setColor(rs.getString("color"));
	                    pd.setConfig(rs.getString("Configuration"));
	                    pd.setPrice(rs.getDouble("price"));
	                    pd.setQuantity(rs.getInt("quantity_in_stock"));
	                    pd.setImageUrl(rs.getString("image_url"));
	                    pd.setProductName(rs.getString("name"));
	                    pd.setBrandName(rs.getString("name"));
	                    pd.setProductLineName(rs.getString("name"));

	                    list.add(pd);
	                }
	            }
	        }
	    } catch (Exception e) {
	        System.err.println("Lỗi khi tìm kiếm sản phẩm: " + e.getMessage());
	        e.printStackTrace();
	    }

	    return list;
	}



}
