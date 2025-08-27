package bean;

public class Product_Line_bean {
	private int product_line_id;
	private int brand_id;
	private String name;
	
	public Product_Line_bean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product_Line_bean(int product_line_id, int brand_id, String name) {
		super();
		this.product_line_id = product_line_id;
		this.brand_id = brand_id;
		this.name = name;
	}

	public int getProduct_line_id() {
		return product_line_id;
	}

	public void setProduct_line_id(int product_line_id) {
		this.product_line_id = product_line_id;
	}

	public int getBrand_id() {
		return brand_id;
	}

	public void setBrand_id(int brand_id) {
		this.brand_id = brand_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	
}
