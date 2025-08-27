package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectDB_dao {
	public Connection cn;
	public void ketnoi() throws Exception {
		// b1: xac dinh he quan tri csdl
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		
		String url = "jdbc:sqlserver://DESKTOP-MLVI5A4\\SQL2022:1433;databaseName=Web_Project; user=sa; password=123;encrypt=true;trustServerCertificate=true";
		cn = DriverManager.getConnection(url);
	}
}
