package bean;

public class Brand_bean {
	private int brand_id;
	private String name;
	
	public Brand_bean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Brand_bean(int brand_id, String name) {
		super();
		this.brand_id = brand_id;
		this.name = name;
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
