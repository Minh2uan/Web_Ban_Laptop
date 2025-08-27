package bean;

public class OrderDetail_bean {
	private int OrderItem_id;
	private int product_detail_id;
	private int quantity;
	private double price_each;
	public int getOrderItem_id() {
		return OrderItem_id;
	}
	public void setOrderItem_id(int orderItem_id) {
		OrderItem_id = orderItem_id;
	}
	public int getProduct_detail_id() {
		return product_detail_id;
	}
	public void setProduct_detail_id(int product_detail_id) {
		this.product_detail_id = product_detail_id;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice_each() {
		return price_each;
	}
	public void setPrice_each(double price_each) {
		this.price_each = price_each;
	}
	public OrderDetail_bean(int orderItem_id, int product_detail_id, int quantity, double price_each) {
		super();
		OrderItem_id = orderItem_id;
		this.product_detail_id = product_detail_id;
		this.quantity = quantity;
		this.price_each = price_each;
	}
	public OrderDetail_bean() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
