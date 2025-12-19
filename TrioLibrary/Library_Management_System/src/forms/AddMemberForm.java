package forms;

import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import classes.Function_class;
import classes.MemberAccount;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class AddMemberForm extends javax.swing.JFrame{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JFrame frame;
	private JTextField fname;
	private JTextField lname;
	private JTextField phoneno;
	private final JLabel lblPhoneNumber = new JLabel("Phone Number:");
	private JTextField text_field_email;
	private JLabel lblEmail;
	private JLabel lbllastName;
	private JLabel lblfirstName;
	private JLabel Jlabel_members;
	private JLabel jlabel_emptyfirstName;
	private JLabel jLabel_EmptyPhone;
	private JLabel jlabel_emptylastName;
	private JComboBox ComboBoxgender;
	private JLabel lbl_emptyemail;
	Function_class func = new Function_class();
	MemberAccount member = new MemberAccount();

	/**
	 * Launch the application.
	 */


	/**
	 * Create the application.
	 */
	public AddMemberForm() {
		
		initialize();
		frame.setVisible(true);
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
	
		
		frame = new JFrame();
		frame.setUndecorated(true);
		frame.getContentPane().setBackground(new Color(255, 255, 255));
		frame.setBounds(100, 100, 394, 631);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//center the form
		frame.setLocationRelativeTo(null);
		JLabel lblcross = new JLabel("x");
		lblcross.setVerticalAlignment(SwingConstants.TOP);
		lblcross.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblcross.setBounds(338, 0, 56, 56);

		lblcross.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        // Close the form
		        frame.dispose();
		    }
		    
		    @Override
		    public void mouseEntered(MouseEvent e) {
		        // Change the label's background or text color when hovered
		        lblcross.setForeground(Color.RED);  // Changes text color to red on hover
		    }

		    @Override
		    public void mouseExited(MouseEvent e) {
		        // Revert to original color when mouse exits
		        lblcross.setForeground(Color.white);  // Reverts text color back to black
		    }
		});

		frame.getContentPane().setLayout(null);
		lblcross.setHorizontalAlignment(SwingConstants.CENTER);
		lblcross.setOpaque(true);
		lblcross.setForeground(new Color(255, 255, 255));
		lblcross.setBackground(new Color(0, 170, 170));
		lblcross.setFont(new Font("Segoe UI", Font.BOLD, 36));
		frame.getContentPane().add(lblcross);
		
		JLabel lblAddMember = new JLabel("Add Member");
		lblAddMember.setBounds(0, 0, 332, 56);
		lblAddMember.setOpaque(true);
		lblAddMember.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddMember.setFont(new Font("Segoe UI", Font.BOLD, 36));
		lblAddMember.setForeground(new Color(255, 255, 255));
		lblAddMember.setBackground(new Color(0, 170, 170));
		frame.getContentPane().add(lblAddMember);
		
		//display image
		func.displayImage(60, 60, "/images/add_member.png", lblAddMember);
		
		fname = new JTextField();
		fname.setBounds(12, 135, 374, 19);
		frame.getContentPane().add(fname);
		fname.setColumns(10);
		
		lblfirstName = new JLabel("First Name:");
		lblfirstName.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblfirstName.setBounds(12, 112, 87, 13);
		frame.getContentPane().add(lblfirstName);
		
		lname = new JTextField();
		lname.setBounds(14, 221, 372, 19);
		frame.getContentPane().add(lname);
		lname.setColumns(10);
		
		lbllastName = new JLabel("Last Name:");
		lbllastName.setFont(new Font("Tahoma", Font.BOLD, 12));
		lbllastName.setBounds(14, 199, 85, 13);
		frame.getContentPane().add(lbllastName);
		
		
		phoneno = new JTextField();
		phoneno.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent evt) {
			
				}
			
			@Override
			public void keyTyped(KeyEvent evt) {
				//allow only numbers on Phone jtextField
				if(!Character.isDigit(evt.getKeyChar()))
				{
					evt.consume();
			}
			}
		});
		phoneno.setBounds(14, 296, 372, 19);
		frame.getContentPane().add(phoneno);
		phoneno.setColumns(10);
		lblPhoneNumber.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblPhoneNumber.setBounds(14, 273, 99, 13);
		frame.getContentPane().add(lblPhoneNumber);
		
		text_field_email = new JTextField();
		text_field_email.setBounds(14, 367, 372, 19);
		frame.getContentPane().add(text_field_email);
		text_field_email.setColumns(10);
		
		lblEmail = new JLabel("Email:");
		lblEmail.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblEmail.setBounds(14, 348, 68, 13);
		frame.getContentPane().add(lblEmail);
		
		ComboBoxgender = new JComboBox();
		ComboBoxgender.setFont(new Font("Tahoma", Font.PLAIN, 11));
		ComboBoxgender.setBounds(14, 437, 374, 19);
		ComboBoxgender.setModel(new DefaultComboBoxModel(new String[] {"Female ", "Male"}));
		ComboBoxgender.setSelectedIndex(1);
		ComboBoxgender.setEditable(true);
		frame.getContentPane().add(ComboBoxgender);
		
		JLabel lblGender = new JLabel("Gender:");
		lblGender.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblGender.setBounds(14, 414, 68, 13);
		frame.getContentPane().add(lblGender);
		
		JButton btnNewmemberButton = new JButton("Add New Member >>");
		btnNewmemberButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewmemberButton.setBounds(64, 564, 268, 29);
		btnNewmemberButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//add a new member
				String firstName = fname.getText();
				String lastName = lname.getText();
				String  phoneNo = phoneno.getText();
				String  email = text_field_email.getText();
				String gender = ComboBoxgender.getSelectedItem().toString();
				
				//check if the textfields are empty
				if(firstName.isEmpty()) {
					jlabel_emptyfirstName.setVisible(true);
				}
				else if (lastName.isEmpty()) {
					jlabel_emptylastName.setVisible(true);
				}
				else if (phoneNo.isEmpty()) {
					jLabel_EmptyPhone.setVisible(true);
				}
				else if (email.isEmpty()) {
					lbl_emptyemail.setVisible(true);
				}
				
				else //if the textfields are not empty
				{
					member.addMember(firstName, lastName, phoneNo, email, gender);
						
				}
				
			}
			
			
		});
		
		btnNewmemberButton.setForeground(new Color(0, 0, 0));
		btnNewmemberButton.setBackground(new Color(240, 240, 240));
		btnNewmemberButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
		frame.getContentPane().add(btnNewmemberButton);
		
		jlabel_emptyfirstName = new JLabel("*enter first name");
		jlabel_emptyfirstName.setFont(new Font("Tahoma", Font.PLAIN, 10));
		jlabel_emptyfirstName.setBounds(14, 152, 185, 13);
		jlabel_emptyfirstName.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				jlabel_emptyfirstName.setVisible(false);
			}
		});
		jlabel_emptyfirstName.setForeground(new Color(255, 0, 0));
		jlabel_emptyfirstName.setBackground(new Color(255, 255, 255));
		frame.getContentPane().add(jlabel_emptyfirstName);
		
		jlabel_emptylastName = new JLabel("*enter last name");
		jlabel_emptylastName.setFont(new Font("Tahoma", Font.PLAIN, 10));
		jlabel_emptylastName.setBounds(14, 238, 185, 13);
		jlabel_emptylastName.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				jlabel_emptylastName.setVisible(false);
			}
		});
		jlabel_emptylastName.setForeground(Color.RED);
		jlabel_emptylastName.setBackground(Color.WHITE);
		frame.getContentPane().add(jlabel_emptylastName);
		
		jLabel_EmptyPhone = new JLabel("*enter phone number");
		jLabel_EmptyPhone.setFont(new Font("Tahoma", Font.PLAIN, 10));
		jLabel_EmptyPhone.setBounds(12, 314, 185, 13);
		jLabel_EmptyPhone.addMouseListener(new MouseAdapter() {
			
			public void mouseClicked(MouseEvent e) {
				jLabel_EmptyPhone.setVisible(false);
			}
		});
		jLabel_EmptyPhone.setForeground(Color.RED);
		jLabel_EmptyPhone.setBackground(Color.WHITE);
		frame.getContentPane().add(jLabel_EmptyPhone);
		
		lbl_emptyemail = new JLabel("*enter email ");
		lbl_emptyemail.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lbl_emptyemail.setBounds(14, 387, 158, 13);
		lbl_emptyemail.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				lbl_emptyemail.setVisible(false);
			}
		});
		lbl_emptyemail.setForeground(Color.RED);
		lbl_emptyemail.setBackground(Color.WHITE);
		frame.getContentPane().add(lbl_emptyemail);
		
		JLabel Jlabel_member = new JLabel("");
		Jlabel_member.setBounds(12, 10, 66, 0);
		Jlabel_member.setFont(new Font("Tahoma", Font.PLAIN, 38));
		frame.getContentPane().add(Jlabel_member);
		
		JLabel jlabel_members = new JLabel("");
		jlabel_members.setBounds(0, 10, 78, 46);
		frame.getContentPane().add(jlabel_members);
		
		jlabel_emptyfirstName.setVisible(false);
		jlabel_emptylastName.setVisible(false);
		jLabel_EmptyPhone.setVisible(false);
		lbl_emptyemail.setVisible(false);
	}
	  
}
