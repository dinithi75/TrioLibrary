package forms;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;

import classes.Function_class;
import classes.MemberAccount;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class EditMemberForm extends javax.swing.JFrame{

	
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
	
	MemberAccount member = new MemberAccount();
	private JTextField jbl_enterId;
	Function_class func = new Function_class();

	/**
	 * Launch the application.
	 */


	/**
	 * Create the application.
	 */
	public EditMemberForm() {
		
		initialize();
		
	}
	

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
	
		
		frame = new JFrame();
		frame.getContentPane().setFont(new Font("Tahoma", Font.PLAIN, 14));
		frame.setUndecorated(true);
		frame.getContentPane().setBackground(new Color(255, 255, 255));
		frame.setBounds(100, 100, 394, 631);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//center the form
		frame.setLocationRelativeTo(null);
		
		frame.setVisible(true);
		
		JLabel lblcrossx = new JLabel("x");
		lblcrossx.setVerticalAlignment(SwingConstants.TOP);
		lblcrossx.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblcrossx.setBounds(338, 0, 56, 56);

		lblcrossx.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        // Close the form
		        frame.dispose();
		    }
		    
		    @Override
		    public void mouseEntered(MouseEvent e) {
		        // Change the label's background or text color when hovered
		        lblcrossx.setForeground(Color.RED);  // Changes text color to red on hover
		    }

		    @Override
		    public void mouseExited(MouseEvent e) {
		        // Revert to original color when mouse exits
		        lblcrossx.setForeground(Color.white);  // Reverts text color back to black
		    }
		});

		frame.getContentPane().setLayout(null);
		lblcrossx.setHorizontalAlignment(SwingConstants.CENTER);
		lblcrossx.setOpaque(true);
		lblcrossx.setForeground(new Color(255, 255, 255));
		lblcrossx.setBackground(new Color(0, 170, 170));
		lblcrossx.setFont(new Font("Segoe UI", Font.BOLD, 36));
		frame.getContentPane().add(lblcrossx);
		
		JLabel lblEditMember = new JLabel("Edit Member");
		lblEditMember.setBounds(0, 0, 332, 56);
		lblEditMember.setOpaque(true);
		lblEditMember.setHorizontalAlignment(SwingConstants.CENTER);
		lblEditMember.setFont(new Font("Segoe UI", Font.BOLD, 36));
		lblEditMember.setForeground(new Color(255, 255, 255));
		lblEditMember.setBackground(new Color(0, 170, 170));
		frame.getContentPane().add(lblEditMember);
		
		//display image
		func.displayImage(50, 50, "/images/edit_member.png", lblEditMember);
		
		fname = new JTextField();
		fname.setBounds(12, 180, 269, 19);
		frame.getContentPane().add(fname);
		fname.setColumns(10);
		
		lblfirstName = new JLabel("First Name:");
		lblfirstName.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblfirstName.setBounds(12, 157, 87, 13);
		frame.getContentPane().add(lblfirstName);
		
		lname = new JTextField();
		lname.setBounds(14, 266, 267, 19);
		frame.getContentPane().add(lname);
		lname.setColumns(10);
		
		lbllastName = new JLabel("Last Name:");
		lbllastName.setFont(new Font("Tahoma", Font.BOLD, 12));
		lbllastName.setBounds(14, 244, 85, 13);
		frame.getContentPane().add(lbllastName);
		
		
		phoneno = new JTextField();
		phoneno.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent evt) {
				//allow only numbers on Phone jtextField
				if(!Character.isDigit(evt.getKeyChar()))
				{
					evt.consume();
				}
			}
		});
		phoneno.setBounds(14, 341, 267, 19);
		frame.getContentPane().add(phoneno);
		phoneno.setColumns(10);
		lblPhoneNumber.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblPhoneNumber.setBounds(14, 318, 99, 13);
		frame.getContentPane().add(lblPhoneNumber);
		
		text_field_email = new JTextField();
		text_field_email.setBounds(14, 412, 267, 19);
		frame.getContentPane().add(text_field_email);
		text_field_email.setColumns(10);
		
		lblEmail = new JLabel("Email:");
		lblEmail.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblEmail.setBounds(14, 393, 68, 13);
		frame.getContentPane().add(lblEmail);
		
		ComboBoxgender = new JComboBox();
		ComboBoxgender.setFont(new Font("Tahoma", Font.PLAIN, 11));
		ComboBoxgender.setBounds(14, 482, 267, 19);
		ComboBoxgender.setModel(new DefaultComboBoxModel(new String[] {"Female ", "Male"}));
		ComboBoxgender.setSelectedIndex(1);
		ComboBoxgender.setEditable(true);
		frame.getContentPane().add(ComboBoxgender);
		
		JLabel lblGender = new JLabel("Gender:");
		lblGender.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblGender.setBounds(14, 459, 68, 13);
		frame.getContentPane().add(lblGender);
		
		JButton btnEditmemberButton = new JButton("Edit Member Info >>");
		btnEditmemberButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnEditmemberButton.setBounds(64, 564, 268, 29);
		btnEditmemberButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//edit the selected member
				
				//get member data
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
					Integer ID = Integer.parseInt(jbl_enterId.getText());
					member.editMember(ID,firstName, lastName, phoneNo, email, gender);
						
				}
				
				
				
			}
			
			
		});
		
		btnEditmemberButton.setForeground(new Color(0, 0, 0));
		btnEditmemberButton.setBackground(new Color(240, 240, 240));
		btnEditmemberButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
		frame.getContentPane().add(btnEditmemberButton);
		
		jlabel_emptyfirstName = new JLabel("*enter first name");
		jlabel_emptyfirstName.setFont(new Font("Tahoma", Font.PLAIN, 10));
		jlabel_emptyfirstName.setBounds(291, 183, 185, 13);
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
		jlabel_emptylastName.setBounds(291, 269, 185, 13);
		jlabel_emptylastName.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				jLabel_EmptyPhone.setVisible(false);
			}
		});
		jlabel_emptylastName.setForeground(Color.RED);
		jlabel_emptylastName.setBackground(Color.WHITE);
		frame.getContentPane().add(jlabel_emptylastName);
		
		jLabel_EmptyPhone = new JLabel("*enter phone number");
		jLabel_EmptyPhone.setBounds(287, 344, 185, 13);
		jLabel_EmptyPhone.addMouseListener(new MouseAdapter() {
			
			public void mouseClicked(MouseEvent e) {
				jLabel_EmptyPhone.setVisible(false);
			}
		});
		jLabel_EmptyPhone.setForeground(Color.RED);
		jLabel_EmptyPhone.setBackground(Color.WHITE);
		frame.getContentPane().add(jLabel_EmptyPhone);
		
		lbl_emptyemail = new JLabel("*enter email ");
		lbl_emptyemail.setBounds(291, 415, 158, 13);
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
		
		JLabel lblEnterId = new JLabel("Enter Member ID:");
		lblEnterId.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblEnterId.setBounds(10, 87, 118, 19);
		frame.getContentPane().add(lblEnterId);
		
		jbl_enterId = new JTextField();
		jbl_enterId.setColumns(10);
		jbl_enterId.setBounds(123, 88, 158, 19);
		frame.getContentPane().add(jbl_enterId);
		
		JButton jButton_Search = new JButton("search");
		jButton_Search.setFont(new Font("Tahoma", Font.BOLD, 11));
		jButton_Search.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				//get member data
				MemberAccount SelectedMember;
				try {
					
					//search member by ID and display data
					Integer ID = Integer.parseInt(jbl_enterId.getText());
					
					SelectedMember = member.getMemberById(ID);
					
					if(SelectedMember != null)
					{
						jbl_enterId.setText(String.valueOf(SelectedMember.getID()));
						fname.setText(SelectedMember.getFirstName());
						lname.setText(SelectedMember.getLastName());
						phoneno.setText(SelectedMember.getPhoneNo());
						text_field_email.setText(SelectedMember.getEmail());
						ComboBoxgender.setSelectedItem(SelectedMember.getGender());
					}
					else
					{
						JOptionPane.showMessageDialog(null,"No Member With This ID Is Found ", "Invalid ID",3);
					}
					
				} catch (SQLException | NumberFormatException ex) {
					
					//e1.printStackTrace();
					JOptionPane.showMessageDialog(null,"Enter a Valid Member ID", "Invalid ID",3);
				} 
				
				
			}
		});
		jButton_Search.setBounds(287, 86, 97, 21);
		frame.getContentPane().add(jButton_Search);
		
		jlabel_emptyfirstName.setVisible(false);
		jlabel_emptylastName.setVisible(false);
		jLabel_EmptyPhone.setVisible(false);
		lbl_emptyemail.setVisible(false);
	}
}
