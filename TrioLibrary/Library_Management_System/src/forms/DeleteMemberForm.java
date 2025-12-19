package forms;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import classes.Function_class;
import classes.MemberAccount;

public class DeleteMemberForm extends javax.swing.JFrame{

	private JFrame frame;
	private JTextField jField_ID;
	private JLabel lblenterID;
	private JLabel jlabel_members;
	private JLabel jTextEmptyField_ID;
	
	MemberAccount member = new MemberAccount();
	Function_class func = new Function_class();

	/**
	 * Launch the application.
	 */

	/**
	 * Create the application.
	 */
	public DeleteMemberForm() {
		initialize();
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		frame = new JFrame();
		frame.setUndecorated(true);
		frame.getContentPane().setBackground(new Color(255, 255, 255));
		frame.setBounds(100, 100, 394, 250);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Center the form
		frame.setLocationRelativeTo(null);
		frame.getContentPane().setLayout(null);

		frame.setVisible(true);
		
		JLabel lblCross = new JLabel("x");
		lblCross.setVerticalAlignment(SwingConstants.TOP);
		lblCross.setBounds(338, 0, 56, 60);
		lblCross.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblCross.setHorizontalAlignment(SwingConstants.CENTER);
		lblCross.setOpaque(true);
		lblCross.setForeground(new Color(255, 255, 255));
		lblCross.setBackground(new Color(0, 170, 170));
		lblCross.setFont(new Font("Segoe UI", Font.BOLD, 34));
		lblCross.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        // Close the form
		        frame.dispose();
		    }
		    
		    @Override
		    public void mouseEntered(MouseEvent e) {
		        lblCross.setForeground(Color.RED); // Changes text color to red on hover
		    }

		    @Override
		    public void mouseExited(MouseEvent e) {
		        lblCross.setForeground(Color.WHITE);  // Reverts text color back to white
		    }
		});
		frame.getContentPane().add(lblCross);
		
		JLabel lblDelete = new JLabel("Delete Member");
		lblDelete.setBounds(0, 0, 332, 60);
		lblDelete.setOpaque(true);
		lblDelete.setHorizontalAlignment(SwingConstants.CENTER);
		lblDelete.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lblDelete.setForeground(new Color(255, 255, 255));
		lblDelete.setBackground(new Color(0, 170, 170));
		frame.getContentPane().add(lblDelete);
		
		//display image
		func.displayImage(50, 50, "/images/remove_member.png", lblDelete);
				
		jField_ID = new JTextField();
		jField_ID.setBounds(96, 127, 277, 19);
		frame.getContentPane().add(jField_ID);
		jField_ID.setColumns(10);
		
		lblenterID = new JLabel("Enter The ID:");
		lblenterID.setBounds(12, 130, 87, 13);
		lblenterID.setFont(new Font("Tahoma", Font.BOLD, 12));
		frame.getContentPane().add(lblenterID);
		
		JButton btnDeletememberButton = new JButton("Delete Member");
		btnDeletememberButton.setBounds( 83, 200, 228, 29);
		btnDeletememberButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnDeletememberButton.setForeground(new Color(0, 0, 0));
		btnDeletememberButton.setBackground(new Color(240, 240, 240));
		btnDeletememberButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
		frame.getContentPane().add(btnDeletememberButton);
		
		// Label for error message (Initially hidden)
		jTextEmptyField_ID = new JLabel("*You must enter the member ID (in digits)");
		jTextEmptyField_ID.setBounds(96, 148, 292, 13);
		jTextEmptyField_ID.setForeground(new Color(255, 0, 0));
		jTextEmptyField_ID.setFont(new Font("Tahoma", Font.PLAIN, 10));
		jTextEmptyField_ID.setVisible(false); // Make it invisible initially
		frame.getContentPane().add(jTextEmptyField_ID);
		
		JLabel jlabel_members = new JLabel("");
		jlabel_members.setBounds(0, 10, 78, 46);
		frame.getContentPane().add(jlabel_members);
		
		// ActionListener for the delete button
		btnDeletememberButton.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e1) {
				try {
					Integer ID = Integer.parseInt(jField_ID.getText());
					
					// Show a confirmation dialog before deleting
					int confirm = JOptionPane.showConfirmDialog(null, "Are You Sure You Want To Delete This Member?", "Confirmation Box", JOptionPane.YES_NO_OPTION);
					
					if (confirm == JOptionPane.YES_OPTION) 
					{
						member.removeMember(ID);
						
						//clear textfields
						jField_ID.setText("");
						
						//hide jlabel (empty message)
						jTextEmptyField_ID.setForeground(Color.white);
						
					}
				} catch (NumberFormatException ex) {
					// Show error message when ID is not valid
					jTextEmptyField_ID.setVisible(true); // Make the label visible when there's an error
					jField_ID.setForeground(Color.RED);
				}
			}
		});
	}
}
