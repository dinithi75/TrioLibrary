package classes;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.mysql.cj.jdbc.*;

//connection between the project and mysql database
public class DB {
	private static String servername = "localhost";
	private static String username = "root";
	private static String dbname = "javaproject_library_management_system";
	private static Integer portNumber = 3306;
	private static String password = "";
	
	//create a function to create and return connection
	public static Connection getConnection() {
		Connection con = null;
		
		MysqlDataSource datasource = new MysqlDataSource();
		datasource.setServerName(servername);
		datasource.setUser(username);
		datasource.setDatabaseName(dbname);
		datasource.setPort(portNumber);
		datasource.setPassword(password);
		
		try {
			con = datasource.getConnection();
		} catch (SQLException e) {
			Logger.getLogger(DB.class.getName()).log(Level.SEVERE, null, e);
		}
		
		return con;
	}

}
