package forms;

import java.awt.EventQueue;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import classes.Book;
import classes.Function_class;
import classes.Issue_Book;
import classes.Users;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import com.toedter.calendar.JDateChooser;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import java.awt.TextArea;
import javax.swing.border.LineBorder;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JPasswordField;
import java.awt.SystemColor;

public class ManageUserForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	Function_class func = new Function_class();
	Book book = new Book ();
	Issue_Book issue = new Issue_Book();
	Users user = new Users();
	private JTable table_users;
	private JLabel lbl_emptyLN;
	private JLabel lbl_emptyFN;
	private JTextField textField_id;
	private JTextField textField_FN;
	private JTextField textField_LN;
	private JTextField textField_UN;
	private JPasswordField passwordField;
	private JPasswordField passwordField_re;
	private JLabel lbl_emptyUN;
	private JLabel lbl_emptyPWD;
	private JComboBox comboBox_userType;
	
//	/**
//	 * Launch the application.
//	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					ManageUserForm frame = new ManageUserForm();
//					frame.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the frame.
	 */
	public ManageUserForm() {
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1220, 691);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		//center the form
		this.setLocationRelativeTo(null);
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(0, 0, 1220, 691);
		contentPane.add(panel);
		panel.setLayout(null);
		
		//add a black border to the panel
		Border panelHeaderBorder = BorderFactory.createMatteBorder(2, 2, 2, 2, new Color(0, 0, 0));
		panel.setBorder(panelHeaderBorder);
		
		JLabel lbl_manageUsers = new JLabel("Manage Users");
		lbl_manageUsers.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_manageUsers.setOpaque(true);
		lbl_manageUsers.setBackground(SystemColor.desktop);
		lbl_manageUsers.setForeground(new Color(255, 255, 255));
		lbl_manageUsers.setFont(new Font("Tahoma", Font.BOLD, 24));
		lbl_manageUsers.setBounds(0, 0, 1134, 77);
		panel.add(lbl_manageUsers);
		
		JLabel label_Close = new JLabel("X");
		label_Close.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				//close the form
				dispose();
			}
		});
		
		label_Close.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		label_Close.setForeground(Color.WHITE);
		label_Close.setHorizontalAlignment(SwingConstants.CENTER);
		label_Close.setFont(new Font("Tahoma", Font.BOLD, 24));
		label_Close.setOpaque(true);
		label_Close.setBackground(SystemColor.desktop);
		label_Close.setBounds(1139, 0, 81, 77);
		panel.add(label_Close);
		
		//display image
		func.displayImage(60, 60, "/images/manage_users.png", lbl_manageUsers);
		
		JLabel lbl_Id = new JLabel("ID:");
		lbl_Id.setFont(new Font("Verdana", Font.PLAIN, 16));
		lbl_Id.setBounds(20, 98, 141, 44);
		panel.add(lbl_Id);
		
		JButton btn_add = new JButton("Add");
		btn_add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//add a new user
				String fname = textField_FN.getText();
				String lname = textField_LN.getText();
				String uname = textField_UN.getText();
				String pwd = String.valueOf(passwordField.getPassword());
				String pwdRe = String.valueOf(passwordField_re.getPassword());
				String userType = comboBox_userType.getSelectedItem().toString();
				
				if (fname.trim().isEmpty()) {//check the first name
					lbl_emptyFN.setVisible(true);
				}
				
				else if (lname.trim().isEmpty()) {//check the last name
					lbl_emptyLN.setVisible(true);
				}
				
				else if (uname.trim().isEmpty()) {//check the username
					lbl_emptyUN.setVisible(true);
				}
				
				else if (pwd.trim().isEmpty()) {//check the password
					lbl_emptyPWD.setVisible(true);
				}
				
				else if (!pwd.equals(pwdRe)) {//check if the password is equal to the re-entered password
					JOptionPane.showMessageDialog(null, "Password does not match");
				}
				
				else if (user.checkUNExists(0, uname)) {
					JOptionPane.showMessageDialog(null, "This Username already exists. Enter again");
				}
				
				else {//if the textfields are not empty
					user.addUser(fname, lname, uname, pwd, userType);
					
					//refresh table
					populateTable();
					
					//reset values
					textField_FN.setText("");
					textField_LN.setText("");
					textField_UN.setText("");
					passwordField.setText("");
					passwordField_re.setText("");
					hideLabels();
				}		
			}
		});
		
		btn_add.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_add.setBounds(20, 634, 120, 35);
		panel.add(btn_add);
		
		JButton btn_edit = new JButton("Edit");
		btn_edit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//edit user info
				String fname = textField_FN.getText();
				String lname = textField_LN.getText();
				String uname = textField_UN.getText();
				String pwd = String.valueOf(passwordField.getPassword());
				String pwdRe = String.valueOf(passwordField_re.getPassword());
				String userType = comboBox_userType.getSelectedItem().toString();
				
				if (fname.trim().isEmpty()) {//check the first name
					lbl_emptyFN.setVisible(true);
				}
				
				else if (lname.trim().isEmpty()) {//check the last name
					lbl_emptyLN.setVisible(true);
				}
				
				else if (uname.trim().isEmpty()) {//check the username
					lbl_emptyUN.setVisible(true);
				}
				
				else if (pwd.trim().isEmpty()) {//check the password
					lbl_emptyPWD.setVisible(true);
				}
				
				else if (!pwd.equals(pwdRe)) {//check if the password is equal to the re-entered password
					JOptionPane.showMessageDialog(null, "Password does not match");
				}
				
				else {//if the textfields are not empty
					try {
						
						int id = Integer.parseInt(textField_id.getText());
						
						//check username already exists and whether it's the current user (the user selected from table) when updating the username
						if (user.checkUNExists(id, uname)) {
							JOptionPane.showMessageDialog(null, "This Username already exists. Enter again");
						}
						
						else {
							user.editUser(id, fname, lname, uname, pwd, userType);
							
							//refresh table
							populateTable();
							
							//reset values
							textField_id.setText("");
							textField_FN.setText("");
							textField_LN.setText("");
							textField_UN.setText("");
							passwordField.setText("");
							passwordField_re.setText("");
							hideLabels();
						}

					} catch (Exception ex) {
						JOptionPane.showMessageDialog(null, "Select a specific user record to be edited");
					}
					
				}
			}
		});
		
		btn_edit.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_edit.setBounds(153, 634, 120, 35);
		panel.add(btn_edit);
	    
	    lbl_emptyLN = new JLabel("*Enter last name");
	    lbl_emptyLN.addMouseListener(new MouseAdapter() {
	    	@Override
	    	public void mouseClicked(MouseEvent e) {
	    		//hide the jlabel when clicked
	    		lbl_emptyLN.setVisible(false);
	    	}
	    });
	    
	    lbl_emptyLN.setForeground(Color.RED);
	    lbl_emptyLN.setFont(new Font("SansSerif", Font.PLAIN, 12));
	    lbl_emptyLN.setBounds(20, 294, 240, 20);
	    panel.add(lbl_emptyLN);
	    
	    JLabel lbl_Firstname = new JLabel("First Name:");
	    lbl_Firstname.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_Firstname.setBounds(20, 147, 141, 44);
	    panel.add(lbl_Firstname);
	    
	    lbl_emptyFN = new JLabel("*Enter first name");
	    lbl_emptyFN.addMouseListener(new MouseAdapter() {
	    	@Override
	    	public void mouseClicked(MouseEvent e) {
	    		//hide this jlabel when clicked
	    		lbl_emptyFN.setVisible(false);
	    	}
	    });
	    
	    lbl_emptyFN.setForeground(Color.RED);
	    lbl_emptyFN.setFont(new Font("SansSerif", Font.PLAIN, 12));
	    lbl_emptyFN.setBounds(20, 214, 196, 20);
	    panel.add(lbl_emptyFN);
	    
	    JLabel lbl_Lastname = new JLabel("Last Name:");
	    lbl_Lastname.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_Lastname.setBounds(20, 233, 141, 35);
	    panel.add(lbl_Lastname);
	    
	    JLabel lbl_Username = new JLabel("Username:");
	    lbl_Username.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_Username.setBounds(20, 313, 141, 35);
	    panel.add(lbl_Username);
	    
	    
	    
	  	//custom jtable
	    // Initialize DefaultTableModel with column names
  	    DefaultTableModel model = new DefaultTableModel(
  	        new Object[][] {
  	            {null, null},
  	            {null, null},
  	            {null, null},
  	            {null, null},
  	            {null, null},
  	        },
  	        new String[] {
  	            "ID", "Name"
  	        }
  	    );
  	    
  	    // Use class-level table variable and set the model
  	    table_users = new JTable(new DefaultTableModel(
  	    	new Object[][] {
  	    	},
  	    	new String[] {
  	    	}
  	    )); 	    
  	    
  	    table_users.setFont(new Font("Tahoma", Font.PLAIN, 16));
  	    table_users.addMouseListener(new MouseAdapter() {
  	    	@Override
  	    	public void mouseClicked(MouseEvent e) {
  	    		//display the selected genre
  	    		//get the selected row index
  	    		int index = table_users.getSelectedRow();
  	    		
  	    		//get values
  	    		String id = table_users.getValueAt(index, 0).toString();
  	    		String firstN = table_users.getValueAt(index, 1).toString();
  	    		String lastN = table_users.getValueAt(index, 2).toString();
  	    		String userN = table_users.getValueAt(index, 3).toString();
  	    		String pwd = table_users.getValueAt(index, 4).toString();
  	    		String userT = table_users.getValueAt(index, 5).toString();
  	    		
  	    		//show data in textfields
  	    		textField_id.setText(id);
  	    		textField_FN.setText(firstN);
  	    		textField_LN.setText(lastN);
  	    		textField_UN.setText(userN);
  	    		passwordField.setText(pwd);
  	    		passwordField_re.setText(pwd);
  	    		comboBox_userType.setSelectedItem(userT);
  	    		
  	    	}
  	    });
  	    
  	    //calling function to customize the table
  	    func.customTable(table_users, panel, 455, 109, 755, 500, new Color (210,180,222));
	    
	    
	    //calling function to customize table header row
	    func.customTableHeader(table_users, new Color (102, 0, 102), 14);
	    
	    JButton btn_delete = new JButton("Delete");
	    btn_delete.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		//delete the selected user
	    		
	    		try {
	    			int id = Integer.parseInt(textField_id.getText());
	    			
	    			//show confirmation message before removing the user
	    			int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this user?");
	    			
	    			if (confirm == JOptionPane.YES_OPTION) {
	    				user.removeUser(id);
	    			}
	    			
	    			populateTable();
	    			
	    			//reset values
	    			textField_id.setText("");
					textField_FN.setText("");
					textField_LN.setText("");
					textField_UN.setText("");
					passwordField.setText("");
					passwordField_re.setText("");
					hideLabels();	
	    			
	    		} catch (Exception ex) {
	    			JOptionPane.showMessageDialog(null, "Select a user record: " + ex.getMessage());
	    		}
	    		
	    	}
	    });
	    
	    btn_delete.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    btn_delete.setBounds(286, 634, 120, 35);
	    panel.add(btn_delete);
	    
	    textField_id = new JTextField();
	    textField_id.setBackground(new Color(255, 255, 255));
	    textField_id.setEditable(false);
	    textField_id.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    textField_id.setBounds(62, 109, 222, 30);
	    panel.add(textField_id);
	    textField_id.setColumns(10);
	    
	    textField_FN = new JTextField();
	    textField_FN.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    textField_FN.setColumns(10);
	    textField_FN.setBounds(20, 184, 386, 30);
	    panel.add(textField_FN);
	    
	    textField_LN = new JTextField();
	    textField_LN.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    textField_LN.setColumns(10);
	    textField_LN.setBounds(20, 264, 386, 30);
	    panel.add(textField_LN);
	    
	    textField_UN = new JTextField();
	    textField_UN.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    textField_UN.setColumns(10);
	    textField_UN.setBounds(20, 343, 386, 30);
	    panel.add(textField_UN);
	    
	    JLabel lbl_Password = new JLabel("Password:");
	    lbl_Password.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_Password.setBounds(20, 392, 141, 35);
	    panel.add(lbl_Password);
	    
	    JLabel lbl_retypePwd = new JLabel("Re-type Password:");
	    lbl_retypePwd.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_retypePwd.setBounds(20, 473, 171, 35);
	    panel.add(lbl_retypePwd);
	    
	    passwordField = new JPasswordField();
	    passwordField.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    passwordField.setBounds(20, 422, 386, 30);
	    panel.add(passwordField);
	    
	    passwordField_re = new JPasswordField();
	    passwordField_re.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    passwordField_re.setBounds(20, 503, 386, 30);
	    panel.add(passwordField_re);
	    
	    lbl_emptyUN = new JLabel("*Enter username");
	    lbl_emptyUN.addMouseListener(new MouseAdapter() {
	    	@Override
	    	public void mouseClicked(MouseEvent e) {
	    		lbl_emptyUN.setVisible(false);
	    	}
	    });
	 
	    lbl_emptyUN.setFont(new Font("SansSerif", Font.PLAIN, 12));
	    lbl_emptyUN.setForeground(Color.RED);
	    lbl_emptyUN.setBounds(20, 373, 240, 20);
	    panel.add(lbl_emptyUN);
	    
	    lbl_emptyPWD = new JLabel("*Enter password");
	    lbl_emptyPWD.addMouseListener(new MouseAdapter() {
	    	@Override
	    	public void mouseClicked(MouseEvent e) {
	    		lbl_emptyPWD.setVisible(false);
	    	}
	    });
	    
	    lbl_emptyPWD.setForeground(Color.RED);
	    lbl_emptyPWD.setFont(new Font("SansSerif", Font.PLAIN, 12));
	    lbl_emptyPWD.setBounds(20, 452, 240, 20);
	    panel.add(lbl_emptyPWD);
	    
	    JLabel lbl_userType = new JLabel("User Type:");
	    lbl_userType.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_userType.setBounds(20, 532, 171, 44);
	    panel.add(lbl_userType);
	    
	    comboBox_userType = new JComboBox();
	    comboBox_userType.setBackground(new Color(255, 255, 255));
	    comboBox_userType.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    comboBox_userType.setModel(new DefaultComboBoxModel(new String[] {"Assistant librarian", "Librarian"}));
	    comboBox_userType.setBounds(20, 572, 386, 30);
	    panel.add(comboBox_userType);
	    
	    //call populate table method
	    populateTable();
	    //hide the lblels
	    hideLabels();
	    
	}
	

    //create a function to populate the jtable with users
	public void populateTable () {
		ArrayList <Users> userList = user.usersList();
		
		//table columns
		String [] colNames = {"USER ID", "FIRST NAME", "LAST NAME", "USERNAME", "PASSWORD", "USER TYPE"};
		
		//table rows
		Object [][] rows = new Object [userList.size()][colNames.length];
		
		for (int i = 0; i < userList.size(); i++) {
			rows [i][0] = userList.get(i).getId();
			rows [i][1] = userList.get(i).getFirstName();
			rows [i][2] = userList.get(i).getLastName();
			rows [i][3] = userList.get(i).getUserName();
			rows [i][4] = userList.get(i).getPassword();
			rows [i][5] = userList.get(i).getUserType();
			
			
		}
		
		DefaultTableModel model = new DefaultTableModel (rows, colNames);
		table_users.setModel(model);
			
	}
	
	//hide the jlabels
	public void hideLabels () {
		lbl_emptyFN.setVisible(false);
		lbl_emptyLN.setVisible(false);
		lbl_emptyUN.setVisible(false);
		lbl_emptyPWD.setVisible(false);	
	}
	
	//function to verify the required fields
	public boolean verif() {
		return true;
	}
}
