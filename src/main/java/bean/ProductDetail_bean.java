package bean;

public class ProductDetail_bean {
	private int productDetail_id;
	private int product_id;
	private String sku;
	private String color;
	private String config;
	private double price;
	private int quantity;
	private String imageUrl;
	private String ProductName;
	private String brandName;  // Thêm brandName
    private String productLineName;  // Thêm productLineName
	public ProductDetail_bean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProductDetail_bean(int productDetail_id, int product_id, String sku, String color, String config,
			double price, int quantity, String imageUrl,String ProductName, String brandName, String productLineName) {
		super();
		this.productDetail_id = productDetail_id;
		this.product_id = product_id;
		this.sku = sku;
		this.color = color;
		this.config = config;
		this.price = price;
		this.quantity = quantity;
		this.imageUrl = imageUrl;
		this.ProductName = ProductName;
		this.brandName = brandName;
		this.productLineName = productLineName;
	}
	public int getProductDetail_id() {
		return productDetail_id;
	}
	public void setProductDetail_id(int productDetail_id) {
		this.productDetail_id = productDetail_id;
	}
	public int getProduct_id() {
		return product_id;
	}
	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}
	public String getSku() {
		return sku;
	}
	public void setSku(String sku) {
		this.sku = sku;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getConfig() {
		return config;
	}
	public void setConfig(String config) {
		this.config = config;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getProductName() {
		return ProductName;
	}
	public void setProductName(String ProductName) {
		this.ProductName = ProductName;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getProductLineName() {
		return productLineName;
	}
	public void setProductLineName(String productLineName) {
		this.productLineName = productLineName;
	}
	
}
