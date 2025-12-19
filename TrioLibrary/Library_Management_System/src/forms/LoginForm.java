package forms;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import classes.DB;
import classes.Function_class;
import classes.Users;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.ImageIcon;

import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import java.awt.Cursor;
import java.awt.SystemColor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_username;
	private JPasswordField passwordField_password;
	private JLabel lblNewLabel_logo;
	classes.Function_class func = new Function_class();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginForm frame = new LoginForm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginForm() {
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 480, 504);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		//center the form
		this.setLocationRelativeTo(null);

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(0, 0, 474, 474);
		contentPane.add(panel);
		panel.setLayout(null);
		
		lblNewLabel_logo = new JLabel("");
		lblNewLabel_logo.setOpaque(true);
		lblNewLabel_logo.setBackground(new Color(255, 255, 255));
		lblNewLabel_logo.setBounds(126, 5, 228, 191);
		panel.add(lblNewLabel_logo);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(185, 185, 255));
		panel_1.setBounds(0, 206, 474, 269);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblUsername = new JLabel("Username:");
		lblUsername.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblUsername.setBounds(20, 23, 87, 21);
		panel_1.add(lblUsername);
		
		textField_username = new JTextField();
		textField_username.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_username.setBounds(20, 54, 430, 30);
		panel_1.add(textField_username);
		textField_username.setColumns(10);
		
		JLabel lblPassword = new JLabel("Password:");
		lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblPassword.setBounds(20, 100, 87, 21);
		panel_1.add(lblPassword);
		
		//login button
		JButton btnNewButton_Login = new JButton("Login");
		btnNewButton_Login.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				//change background color when mouse enters
				btnNewButton_Login.setBackground(new Color (251, 182, 87));
				btnNewButton_Login.setForeground(Color.white);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				btnNewButton_Login.setBackground(Color.white);
				btnNewButton_Login.setForeground(Color.black);
			}
		});
		btnNewButton_Login.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton_Login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//get the username and the password
				String username = textField_username.getText();
				String password = String.valueOf(passwordField_password.getPassword());
				
				//check whether the fields are empty
				if (username.trim().equals("") || password.trim().equals("")) {
					JOptionPane.showMessageDialog (null, "Fields cannot be empty");
				}
				
				else {
					
					Users user = new Users().tryLogin(username, password);
					
					//check if the user exists
					if (user != null) {
						//display login successful
						JOptionPane.showMessageDialog (null, "Login successfull");
						
						DashboardForm dashboard = new DashboardForm ();
						
						//if the user type is admin show all menu elements
						//if the user type is librarian don't show manage users
						if (user.getUserType().equals("Librarian")) {
							dashboard.btn_manageUser.setVisible(false);
						}
						
						//if the user type is assistant librarian only show manage books & manage users
						else if (user.getUserType().equals("Assistant librarian")) {
							dashboard.btn_manageUser.setVisible(false);
							dashboard.lblNewLabel_Circulation.setVisible(false);
							dashboard.btn_issueBook.setVisible(false);
							dashboard.btn_returnBook.setVisible(false);
							
						}
						
						//display the dashboard form
						dashboard.setVisible(true);
						//display the first name 
						dashboard.lbl_welcomeUser.setText("Welcome " + user.getFirstName());
						//close the login form 
						dispose();
					}
					
					//if the user doesn't exist
					else {
						//display error
						JOptionPane.showMessageDialog (null, "Incorrect Username or Password");
					}
					
				}
			}
		});
		
		btnNewButton_Login.setForeground(SystemColor.desktop);
		btnNewButton_Login.setFont(new Font("Verdana", Font.PLAIN, 24));
		btnNewButton_Login.setBackground(Color.WHITE);
		btnNewButton_Login.setBounds(20, 200, 430, 39);
		panel_1.add(btnNewButton_Login);
		
		passwordField_password = new JPasswordField();
		passwordField_password.setBounds(20, 131, 430, 30);
		panel_1.add(passwordField_password);
		
		//display image
		func.displayImage(lblNewLabel_logo.getWidth(), lblNewLabel_logo.getHeight(), "/images/Login_logo.png", lblNewLabel_logo);
				
	}
}
