package bean;


import java.sql.Timestamp;

public class Order_bean {
	private int order_id;
	private int User_id;
	private Timestamp order_date;
	private int status;
	private double total_amount;
	private String shipping_address;
	private String payment_method;
	
	private String fullname;
	private String phone_number;
	public int getOrder_id() {
		return order_id;
	}
	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}
	public int getUser_id() {
		return User_id;
	}
	public void setUser_id(int user_id) {
		User_id = user_id;
	}
	public Timestamp getOrder_date() {
		return order_date;
	}
	public void setOrder_date(Timestamp order_date) {
		this.order_date = order_date;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public double getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(double total_amount) {
		this.total_amount = total_amount;
	}
	public String getShipping_address() {
		return shipping_address;
	}
	public void setShipping_address(String shipping_address) {
		this.shipping_address = shipping_address;
	}
	public String getPayment_method() {
		return payment_method;
	}
	public void setPayment_method(String payment_method) {
		this.payment_method = payment_method;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getPhone_number() {
		return phone_number;
	}
	public void setPhone_number(String phone_number) {
		this.phone_number = phone_number;
	}
	public Order_bean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order_bean(int order_id, int user_id, Timestamp order_date, int status, double total_amount,
			String shipping_address, String payment_method, String fullname, String phone_number) {
		super();
		this.order_id = order_id;
		User_id = user_id;
		this.order_date = order_date;
		this.status = status;
		this.total_amount = total_amount;
		this.shipping_address = shipping_address;
		this.payment_method = payment_method;
		this.fullname = fullname;
		this.phone_number = phone_number;
	}
	
	
	
}
