package bo;

import java.util.ArrayList;
import java.util.List;

import bean.ProductDetail_bean;
import dao.Brand_dao;
import dao.ProductLine_dao;
import dao.Product_dao;
import dao.ProductDetail_dao;

public class Product_bo {

    // Các DAO
    Brand_dao brandDao = new Brand_dao();
    ProductLine_dao productLineDao = new ProductLine_dao();
    Product_dao productDao = new Product_dao();
    ProductDetail_dao productDetailDao = new ProductDetail_dao();
   
    /**
     * Thêm sản phẩm đầy đủ: Brand -> ProductLine -> Product -> ProductDetail
     */
    
    //productdetail bean chứa dữ liệu từ form, add thông tin thì lấy từ productdetail bean
    public boolean addFullProduct(ProductDetail_bean detailBean) {
        try {
            // Brand
            int brandId = brandDao.getBrandId(detailBean.getBrandName());
            if (brandId == -1) {
                System.out.println("Không thêm được brand: " + detailBean.getBrandName());
                return false;
            }

            // ProductLine
            int productLineId = productLineDao.getOrCreateProductLineId(detailBean.getProductLineName(), brandId);
            if (productLineId == -1) {
                System.out.println("Không thêm được product line: " + detailBean.getProductLineName());
                return false;
            }

            // Product
            int productId = productDao.getProductId(detailBean);
            if (productId == -1) {
                System.out.println("Không thêm được product: " + detailBean.getProductName());
                return false;
            }

            // ProductDetail
            detailBean.setProduct_id(productId);
            boolean success = productDetailDao.addProductDetail(detailBean);
            if (!success) {
                System.out.println("Không thêm được chi tiết sản phẩm!");
            }

            return success;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        
       }

  //lấy thông tin sản phẩm để hiển thị
    public List<ProductDetail_bean> getAllProducts() {
        try {
			return productDetailDao.getAllProducts();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ArrayList<ProductDetail_bean>();
		}
    }
    
    //lấy thông tin sản phẩm theo product id để hiển thị chi tiết
    public ProductDetail_bean getProductDetailById(int productDetailId) {
        try {
            return productDetailDao.getProductDetailById(productDetailId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    
    //gọi hàm cập nhật productdetail ở dao
    public boolean updateProductDetail(ProductDetail_bean productDetailBean) {
    try {
        return productDetailDao.updateProductDetail(productDetailBean);
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
    //
    public boolean deleteProductDetailAndMaybeProduct(int productDetailId,int productId) {
        ProductDetail_dao dao = new ProductDetail_dao();
        return dao.deleteProductDetailAndMaybeProduct(productDetailId,productId);
    }
    
    
    //gọi hàm tìm kiếm
    public List<ProductDetail_bean> searchProducts(String keyword) {
        return productDetailDao.searchProducts(keyword);
    }

}

