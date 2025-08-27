package bean;

public class Product_bean {
	private int product_id;
	private int product_line_id;
	private String name;
	
	public Product_bean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product_bean(int product_id, int product_line_id, String name) {
		super();
		this.product_id = product_id;
		this.product_line_id = product_line_id;
		this.name = name;
	}

	public int getProduct_id() {
		return product_id;
	}

	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}

	public int getProduct_line_id() {
		return product_line_id;
	}

	public void setProduct_line_id(int product_line_id) {
		this.product_line_id = product_line_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}
