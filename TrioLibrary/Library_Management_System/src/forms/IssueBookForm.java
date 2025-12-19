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
import classes.MemberAccount;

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

public class IssueBookForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	Function_class func = new Function_class();
	Book book = new Book ();
	MemberAccount member = new MemberAccount ();
	Issue_Book issue = new Issue_Book();
	private JSpinner spinner_bookId;
	private JSpinner spinner_memberId;
	private JTextArea textArea_note;
	private JDateChooser dateChooser_issueDate;
	private JDateChooser dateChooser_returnDate;
	private JLabel lbl_BookName;
	private JLabel lbl_available;
	private JLabel lbl_MemberFullName;
	private boolean book_exist = false;
	private boolean member_exist = false;
	

//	/**
//	 * Launch the application.
//	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					IssueBookForm frame = new IssueBookForm();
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
	public IssueBookForm() {
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 578, 555);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		//center the form
		this.setLocationRelativeTo(null);
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(0, 0, 578, 555);
		contentPane.add(panel);
		panel.setLayout(null);
		
		//add a gray border to the panel
		Border panelHeaderBorder = BorderFactory.createMatteBorder(2, 2, 2, 2, new Color(0, 0, 128));
		panel.setBorder(panelHeaderBorder);
		
		JLabel lblIssueBook = new JLabel("Issue Book");
		lblIssueBook.setHorizontalAlignment(SwingConstants.CENTER);
		lblIssueBook.setOpaque(true);
		lblIssueBook.setBackground(new Color(0, 0, 128));
		lblIssueBook.setForeground(new Color(255, 255, 255));
		lblIssueBook.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblIssueBook.setBounds(0, 0, 491, 77);
		panel.add(lblIssueBook);
		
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
		label_Close.setBackground(new Color(0, 0, 128));
		label_Close.setBounds(496, 0, 81, 77);
		panel.add(label_Close);
		
		//display image
		func.displayImage(60, 55, "/images/issue_book.png", lblIssueBook);
		
		JLabel lblEnterBookId = new JLabel("Enter Book ID:");
		lblEnterBookId.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEnterBookId.setFont(new Font("Verdana", Font.PLAIN, 16));
		lblEnterBookId.setBounds(20, 98, 141, 44);
		panel.add(lblEnterBookId);
		
		JButton btn_Issue = new JButton("Issue");
		btn_Issue.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//issue a book
				int book_id = (int) spinner_bookId.getValue();
				int member_id = (int) spinner_memberId.getValue();
				String note = textArea_note.getText();
				
				SimpleDateFormat dateFormat = new SimpleDateFormat ("yyyy-MM-dd");
				
				try {
					String issueDate = dateFormat.format(dateChooser_issueDate.getDate());
					String returnDate = dateFormat.format(dateChooser_returnDate.getDate());
					
					//before issuing a book, check whether the return date came 
					Date issDate = dateFormat.parse(issueDate);
					Date rtnDate = dateFormat.parse(returnDate);
					
					//check if the book and member exists
					if (!book_exist) {//if the book doesn't exists
						JOptionPane.showMessageDialog(null, "Check if this book exist by clicking the search book button");
					}
					
					else if (!member_exist) {//if the member doesn't exists
						JOptionPane.showMessageDialog(null, "Check if this member exist by clicking the search member button");
					}
					
					//check if the book is available
					else if (!issue.checkBookAvailability(book_id)){
						JOptionPane.showMessageDialog(null, "This book is not available");
					}
					
					else if (rtnDate.before(issDate)) {//if the return date is earlier than the issue date
						JOptionPane.showMessageDialog(null, "The return date must be after the issue date");
					}
					
					else {
						issue.addIssue(book_id, member_id, "issued", issueDate, returnDate, note);
						
						//update quantity after issue
						int quantity = new Book().getBookById(book_id).getQuantity(); //get the book quantity
						book.setQuantity_update(book_id, quantity-1); //update the book quantity
						
						
						//reset fields
						spinner_bookId.setValue(0);
						spinner_memberId.setValue(0);
						lbl_BookName.setText("Book Name");
						lbl_MemberFullName.setText("Member Full name");
						lbl_available.setText ("Yes or No");
					    lbl_available.setForeground(new Color(113, 113, 255));
					    dateChooser_issueDate.setDate(new Date());
					    dateChooser_returnDate.setDate(new Date());
					    book_exist = false;
					    member_exist = false;
					    textArea_note.setText("");

					}
					
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Select Issue date and Return date");
				
				}
			}
		});
		
		btn_Issue.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_Issue.setBounds(98, 502, 188, 35);
		panel.add(btn_Issue);
		
		JButton btn_Cancel = new JButton("Cancel");
		btn_Cancel.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        // Reset all fields and labels
		        spinner_bookId.setValue(0);
		        spinner_memberId.setValue(0);
		        lbl_BookName.setText("Book Name");
		        lbl_MemberFullName.setText("Member Full Name");
		        lbl_available.setText("Yes or No");
		        lbl_available.setForeground(new Color(113, 113, 255));
		        dateChooser_issueDate.setDate(new Date());
		        dateChooser_returnDate.setDate(new Date());
		        textArea_note.setText("");

		        // Set flags back to false
		        book_exist = false;
		        member_exist = false;

		        //show a message indicating the operation was canceled
		        JOptionPane.showMessageDialog(null, "Book issue process canceled.");
		    }
		});
		
		btn_Cancel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_Cancel.setBounds(290, 502, 188, 35);
		panel.add(btn_Cancel);

	    JButton btn_searchBook = new JButton("Search Book");
	    btn_searchBook.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		
	    		//check whether the book is available
	    		
	    		//get the book id
	    		int book_id = (int) spinner_bookId.getValue();
	    		
	    		try {
	    			//get the book by id
	    			Book selectedBook = book.getBookById(book_id);
	    			
	    			//display the book title
	    			if (selectedBook != null){ //book exist
	    				//display the book title
	    				lbl_BookName.setText(selectedBook.getName());
	    				
	    				//set the book exist to true
	    				book_exist = true;
	    				
	    				//display availability
	    				if (issue.checkBookAvailability (book_id)){
	    					lbl_available.setText ("Yes");
	    					lbl_available.setForeground (Color.green);
	    					
	    				}
	    				
	    				else {
	    					lbl_available.setText ("No");
	    					lbl_available.setForeground (Color.red);
	    					
	    				}
	    			}
	    			
	    			else {
	    			//if this book does not exist 
	    				JOptionPane.showMessageDialog(null, "This book does not exist");
	    				lbl_BookName.setText ("Book Name");
	    				book_exist = false;
	    				lbl_available.setText ("Yes or No");
					    lbl_available.setForeground(new Color(113, 113, 255));

	    			}

	    		} catch (SQLException ex) {
	    			Logger.getLogger(Function_class.class.getName()).log(Level.SEVERE, null, ex);

	    		}
	    	}
	    });
	    
	    btn_searchBook.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    btn_searchBook.setBounds(419, 105, 141, 30);
	    panel.add(btn_searchBook);
	    
	    lbl_BookName = new JLabel("Book Name");
	    lbl_BookName.setForeground(new Color(113, 113, 255));
	    lbl_BookName.setFont(new Font("SansSerif", Font.PLAIN, 12));
	    lbl_BookName.setBounds(171, 140, 240, 20);
	    panel.add(lbl_BookName);
	    
	    JLabel lblEnterMemberId = new JLabel("Enter Member ID:");
	    lblEnterMemberId.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lblEnterMemberId.setBounds(20, 175, 151, 44);
	    panel.add(lblEnterMemberId);
	    
	    lbl_MemberFullName = new JLabel("Member Full Name");
	    lbl_MemberFullName.setForeground(new Color(113, 113, 255));
	    lbl_MemberFullName.setFont(new Font("SansSerif", Font.PLAIN, 12));
	    lbl_MemberFullName.setBounds(171, 217, 196, 20);
	    panel.add(lbl_MemberFullName);
	    
	    JButton btn_searchMember = new JButton("Search Member");
	    btn_searchMember.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		//search member by id and display full name
	    		
	    		//get the member id
	    		int member_id = (int) spinner_memberId.getValue();
	    		
	    		try {
	    			//get the member by id
	    			MemberAccount selectedMember = member.getMemberById(member_id);
	    			
	    			//display the member full-name
	    			if (selectedMember != null){ //member exist
	    				//display the member full-name
	    				lbl_MemberFullName.setText(selectedMember.getFirstName() + " " + selectedMember.getLastName());
	    				
	    				//set the book exist to true
	    				member_exist = true;
	    			}
	    			
	    			else {
	    			//if this member does not exist 
	    				JOptionPane.showMessageDialog(null, "This member does not exist");
	    				member_exist = false;
	    				lbl_MemberFullName.setText ("Member Full Name");
	    			}

	    		} catch (SQLException ex) {
	    			Logger.getLogger(Function_class.class.getName()).log(Level.SEVERE, null, ex);

	    		}
	    	}
	    });
	    
	    btn_searchMember.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    btn_searchMember.setBounds(419, 182, 141, 30);
	    panel.add(btn_searchMember);
	    
	    JLabel lblBookAvailability = new JLabel("Book Availability:");
	    lblBookAvailability.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lblBookAvailability.setBounds(20, 245, 151, 44);
	    panel.add(lblBookAvailability);
	    
	    lbl_available = new JLabel("Yes or No");
	    lbl_available.setForeground(new Color(113, 113, 255));
	    lbl_available.setFont(new Font("SansSerif", Font.BOLD, 16));
	    lbl_available.setBounds(175, 256, 196, 20);
	    panel.add(lbl_available);
	    
	    JLabel lbl_issueDate = new JLabel("Issue Date:");
	    lbl_issueDate.setHorizontalAlignment(SwingConstants.RIGHT);
	    lbl_issueDate.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_issueDate.setBounds(20, 294, 141, 44);
	    panel.add(lbl_issueDate);
	    
	    dateChooser_issueDate = new JDateChooser();
	    dateChooser_issueDate.setBounds(171, 300, 222, 30);
	    panel.add(dateChooser_issueDate);
	    
	    JLabel lbl_returnDate = new JLabel("Return Date:");
	    lbl_returnDate.setHorizontalAlignment(SwingConstants.RIGHT);
	    lbl_returnDate.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_returnDate.setBounds(20, 340, 141, 44);
	    panel.add(lbl_returnDate);
	    
	    dateChooser_returnDate = new JDateChooser();
	    dateChooser_returnDate.setBounds(171, 346, 222, 30);
	    panel.add(dateChooser_returnDate);
	    
	    spinner_bookId = new JSpinner();
	    spinner_bookId.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    spinner_bookId.setBounds(171, 105, 222, 30);
	    panel.add(spinner_bookId);
	    
	    spinner_memberId = new JSpinner();
	    spinner_memberId.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    spinner_memberId.setBounds(171, 182, 222, 30);
	    panel.add(spinner_memberId);
	    
	    JLabel lbl_note = new JLabel("Note:");
	    lbl_note.setHorizontalAlignment(SwingConstants.RIGHT);
	    lbl_note.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_note.setBounds(20, 385, 141, 44);
	    panel.add(lbl_note);
	    
	    textArea_note = new JTextArea();
	    textArea_note.setBorder(new LineBorder(new Color(0, 0, 0)));
	    textArea_note.setBounds(171, 391, 389, 89);
	    panel.add(textArea_note);
	    
	    
	}
	

	//function to verify the required fields
	public boolean verif() {
		return true;
	}
}
