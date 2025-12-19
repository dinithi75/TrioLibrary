package forms;

import java.awt.Color;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import classes.Book;
import classes.Function_class;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DeleteBookForm extends javax.swing.JFrame   {

	private JFrame frmAddNewBook;
	private JTextField ISBNtextField;
	
	Book book = new Book();
	Function_class func = new Function_class();

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					DeleteBookForm window = new DeleteBookForm();
//					//window.frmAddNewBook.setLocationRelativeTo(null);
//					window.frmAddNewBook.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the application.
	 */
	public DeleteBookForm() {
		initialize();
		frmAddNewBook.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	
	
	private void initialize() {
		frmAddNewBook = new JFrame();
	    frmAddNewBook.setUndecorated(true);  
	    frmAddNewBook.getContentPane().setBackground(new Color (255,255,255));
	    frmAddNewBook.setBounds(100, 100, 394, 250);
		frmAddNewBook.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    
		frmAddNewBook.setAlwaysOnTop(false);
	    frmAddNewBook.setResizable(true);
	    
	    frmAddNewBook.setLocationRelativeTo(null);
		frmAddNewBook.getContentPane().setLayout(null);
	    
//		frame.setVisible(true);
		
		JLabel lblISBN = new JLabel("Enter the book ISBN :");
		lblISBN.setBounds(65, 114, 134, 14);
		lblISBN.setFont(new Font("Century Gothic", Font.BOLD, 12));
		frmAddNewBook.getContentPane().add(lblISBN);
		
		ISBNtextField = new JTextField();
		ISBNtextField.setBounds(191, 112, 113, 20);
		frmAddNewBook.getContentPane().add(ISBNtextField);
		ISBNtextField.setColumns(10);
		
		JButton RemoveBookbtnNewButton = new JButton("Remove Book");
		RemoveBookbtnNewButton.setBounds(29, 178, 148, 23);
		RemoveBookbtnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Book book = new Book();
				String ISBN = ISBNtextField.getText();
				
				
					try {
							book.removeBook(ISBN);
					
					}catch(Exception ex) {
						JOptionPane.showMessageDialog(null, ex.getMessage(),"Delete error",2);
					}
						
					
				}
						
			
		});
		frmAddNewBook.getContentPane().add(RemoveBookbtnNewButton);
		
		JButton CancelbtnCancel = new JButton("Cancel");
		CancelbtnCancel.setBounds(191, 178, 148, 23);
		CancelbtnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ISBNtextField.setText("");
				frmAddNewBook.dispose();
			}
		});
		frmAddNewBook.getContentPane().add(CancelbtnCancel);
		// close the window code 
		
		
		
		JLabel lblNewLabel = new JLabel("Remove Book",JLabel.CENTER);
		lblNewLabel.setBounds(0, 0, 314, 60);
		lblNewLabel.setForeground(new Color(0, 0, 102));
		lblNewLabel.setBackground(new Color(102, 102, 153));
		lblNewLabel.setOpaque(true);
		lblNewLabel.setFont(new Font("Century Gothic", Font.BOLD, 25));
		frmAddNewBook.getContentPane().add(lblNewLabel);
		
		//display image
		func.displayImage(60, 60, "/images/remove_book.png", lblNewLabel);
		
		JLabel lblX = new JLabel("X", SwingConstants.CENTER);
		lblX.setBounds(319, 0, 75, 60);
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				frmAddNewBook.dispose();
			}
		});
		lblX.setOpaque(true);
		lblX.setForeground(new Color(0, 0, 102));
		lblX.setFont(new Font("Century Gothic", Font.BOLD, 25));
		lblX.setBackground(new Color(102, 102, 153));
		frmAddNewBook.getContentPane().add(lblX);
		
		
	}
}
