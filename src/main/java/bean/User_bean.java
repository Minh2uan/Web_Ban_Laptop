package bean;

public class User_bean {
	private int User_id;
	private String UserName;
	private String password;
	private String fullname;
	private String email;
	private String phone_number;
	private String address;
	private int role;
	
	
	public User_bean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User_bean(int user_id, String userName, String password, String fullname, String email, String phone_number,
			String address, int role) {
		User_id = user_id;
		UserName = userName;
		this.password = password;
		this.fullname = fullname;
		this.email = email;
		this.phone_number = phone_number;
		this.address = address;
		this.role = role;
	}
	
	
	
	/*Getter , Setter*/
	public int getUser_id() {
		return User_id;
	}
	public void setUser_id(int user_id) {
		User_id = user_id;
	}
	public String getUserName() {
		return UserName;
	}
	public void setUserName(String userName) {
		UserName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone_number() {
		return phone_number;
	}
	public void setPhone_number(String phone_number) {
		this.phone_number = phone_number;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getRole() {
		return role;
	}
	public void setRole(int role) {
		this.role = role;
	}
}




