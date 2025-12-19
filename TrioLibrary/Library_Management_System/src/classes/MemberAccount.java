package classes;

import java.lang.reflect.Member;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;

public class MemberAccount {

	private int ID;
	private String firstName;
	private String lastName;
	private String phoneNo;
	private String email;
	private String gender;
	
	public MemberAccount() {}

	public MemberAccount(int ID,String firstName, String lastName, String phoneNo, String email,String gender ){
		
		this.ID = ID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNo = phoneNo;
		this.email = email;
		this.gender = gender;
	}

	public int getID() {
		return ID;
	}

	public void setID(int ID) {
		this.ID = ID;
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

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	//Insert a new memeber function
	public void addMember(String firstName, String lastName, String phoneNo, String email,String gender) 
	{
		String insertQuery = "INSERT INTO `member`(`firstName`, `lastName`, `phoneNo`, `email`, `gender`) VALUES (?,?,?,?,?)";
	
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(insertQuery);
			
			ps.setString(1, firstName);
			ps.setString(2, lastName);
			ps.setString(3, phoneNo);
			ps.setString(4, email);
			ps.setString(5, gender);
			
			if(ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null,"Member Added", "add  member",1);
			}
			
			else {
				JOptionPane.showMessageDialog(null,"Member not Added", "add  member",2);
			}
		}catch (SQLException ex) {
			Logger.getLogger(MemberAccount.class.getName()).log(Level.SEVERE, null,ex);
		}
	}
		
	//edit Member by ID function
	public void editMember(int ID,String firstName, String lastName, String phoneNo, String email,String gender)
	{
		String editQuery = "UPDATE member SET `firstName`=?,`lastName`=?,`phoneNo`=?,`email`=?,`gender`=? WHERE ID =?";
				
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(editQuery);
			
			ps.setString(1, firstName);
			ps.setString(2, lastName);
			ps.setString(3, phoneNo);
			ps.setString(4, email);
			ps.setString(5, gender);
			ps.setInt(6,ID);
			
			if(ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null,"Member Edited", "edit  member",1);
			}
			
			else {
				JOptionPane.showMessageDialog(null,"Member not Edited", "edit  member",2);
			}
			}catch (SQLException ex) {
				Logger.getLogger(MemberAccount.class.getName()).log(Level.SEVERE, null,ex);
			}
	 }
	
	//remove memebr by ID
	public void removeMember(int ID) 
	{
		String removeQuery = "DELETE FROM member WHERE ID = ?";
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(removeQuery);
			
			ps.setInt(1, ID);
			
			if(ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null,"Member Deleted", "remove",1);
			}
			
			else {
				JOptionPane.showMessageDialog(null,"Member not Deleted", "remove",2);
			}
			}catch (SQLException ex) {
				Logger.getLogger(MemberAccount.class.getName()).log(Level.SEVERE, null,ex);
			}
			
		}	
	
	//get member by ID
			public MemberAccount getMemberById(Integer ID) throws SQLException
			{
				Function_class func = new Function_class();
				
				String query = "SELECT * FROM `member` WHERE `ID` = "+ ID;
				ResultSet rs = func.getData(query);
				
				if(rs.next())
				{
					
					return new MemberAccount(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6));
				}
				else 
				{
					return null;
				}

		}
		
		public ArrayList<MemberAccount>membersList(String query)
		{
			ArrayList<MemberAccount> mList = new ArrayList<>();
			classes.Function_class func = new Function_class();
			
			try {
				
				if (query.equals(""))//if the user enter empty string make this the default select
				{
					query = "SELECT * FROM `member`";
				}
				
				ResultSet rs = func.getData(query);
				
				MemberAccount member;
				
				while(rs.next()) 
				{
					member = new MemberAccount(rs.getInt("ID"),rs.getString("firstName"),rs.getString("lastName"),rs.getString("phoneNo"),rs.getString("email"),rs.getString("gender"));
					mList.add(member);
				}
			}catch (SQLException ex) {
				Logger.getLogger(MemberAccount.class.getName()).log(Level.SEVERE, null, ex);
			}
			return mList;
			
		}
			
}



