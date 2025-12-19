package classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;

public class Users {
	private int id;
	private String firstName;
	private String lastName;
	private String userName;
	private String password;
	private String userType; //admin, librarian or assistant librarian
	
	Function_class func = new Function_class();
	
	public Users() {
	}
	
	public Users(int id, String firstName, String lastName, String userName, String password, String userType) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.userName = userName;
		this.password = password;
		this.userType = userType;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public String getUserName() {
		return userName;
	}
	
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	//function to insert a new user
	public void addUser (String firstName, String lastName, String userName, String password, String userType) {
		String insertQUery = "INSERT INTO `user`(`firstName`, `lastName`, `userName`, `password`, `userType`) VALUES (?,?,?,?,?);";
		
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(insertQUery);
			
			ps.setString(1, firstName);
			ps.setString(2, lastName);
			ps.setString(3, userName);
			ps.setString(4, password);
			ps.setString(5, userType);
			
			if (ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null, "User added");
			}
			
			else {
				JOptionPane.showMessageDialog(null, "User cannot be added");
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Users.class.getName()).log(Level.SEVERE, null, e);
		
		}
	}
	
	//function to edit user
	public void editUser (int id, String firstName, String lastName, String userName, String password, String userType) {
		String updateQUery = "UPDATE `user` SET firstName = ?, lastName = ?, userName = ?, password = ?, userType = ? WHERE id = ?;";
		
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(updateQUery);
			
			ps.setString(1, firstName);
			ps.setString(2, lastName);
			ps.setString(3, userName);
			ps.setString(4, password);
			ps.setString(5, userType);
			ps.setInt(6, id);
			
			if (ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null, "User edited");
			}
			
			else {
				JOptionPane.showMessageDialog(null, "User cannot be edited");
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Users.class.getName()).log(Level.SEVERE, null, e);
		
		}
	}
	
	//function to remove a user
	public void removeUser (int id) {
		String deleteQuery = "DELETE FROM `user` WHERE `id`= ?";
		
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(deleteQuery);
			
			ps.setInt(1, id);
			
			if (ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null, "User deleted");
			}
			
			else {
				JOptionPane.showMessageDialog(null, "User cannot be deleted");
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Users.class.getName()).log(Level.SEVERE, null, e);
		
		}
	}
	
	//function to check if the username already exists
	public boolean checkUNExists (int id, String userName) {
		ResultSet rs = func.getData("SELECT * FROM user WHERE username = '" + userName + "' and id <> '" + id + "';");
		
		boolean exists = false;
		
		
		try {
			if (rs.next()) {
				exists = true;
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Users.class.getName()).log(Level.SEVERE, null, e);
		
		}
		
		return exists;
	}

	//function to populate an arrayList with users
	public ArrayList <Users> usersList (){
		//create a list
		ArrayList <Users> userList = new ArrayList <>();
		
		try {
			//do not show admin data
			ResultSet rs = func.getData ("SELECT * FROM user WHERE userType <> 'Admin'");
			
			Users user;
			
			while (rs.next()) {
				//id, firstName, lastName, userName, password, userType
				user = new Users (rs.getInt("id"), rs.getString("firstName"), rs.getString("lastName"), 
								  rs.getString("userName"), rs.getString("password"), rs.getString("userType"));
				userList.add(user);
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Users.class.getName()).log(Level.SEVERE, null, e);
		
		}
		
		return userList;
	}
	
	//function to allow the user to login
	public Users tryLogin (String userName, String password) {
		ResultSet rs = func.getData("SELECT * FROM user WHERE userName = '" + userName + "' AND password = '" + password + "';");
		Users user = null;
		
		try {
			if (rs.next()) {
				user = new Users(rs.getInt("id"), rs.getString("firstName"), rs.getString("lastName"), 
						  		 rs.getString("userName"), rs.getString("password"), rs.getString("userType"));
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Users.class.getName()).log(Level.SEVERE, null, e);
		
		}
		
		return user;
		
	}
}
