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
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class ReturnBookForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	Function_class func = new Function_class();
	Book book = new Book ();
	MemberAccount member = new MemberAccount ();
	Issue_Book issue = new Issue_Book();
	private JTable table_books;
	private JSpinner spinner_bookId;
	private JSpinner spinner_memberId;
	private JTextArea textArea_note;
	private JDateChooser dateChooser_issueDate;
	private JDateChooser dateChooser_returnDate;
	private JLabel lbl_BookName;
	private JLabel lbl_MemberFullName;
	private boolean book_exist = false;
	private boolean member_exist = false;
	private JComboBox comboBox_status;
	private JPanel panel_1;

//	/**
//	 * Launch the application.
//	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					ReturnBookForm frame = new ReturnBookForm();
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
	public ReturnBookForm() {
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1220, 555);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		//center the form
		this.setLocationRelativeTo(null);
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(0, 0, 1220, 555);
		contentPane.add(panel);
		panel.setLayout(null);
		
		//add a gray border to the panel
		Border panelHeaderBorder = BorderFactory.createMatteBorder(2, 2, 2, 2, new Color(191, 54, 12));
		panel.setBorder(panelHeaderBorder);
		
		JLabel lblIssueBook = new JLabel("Return Book");
		lblIssueBook.setHorizontalAlignment(SwingConstants.CENTER);
		lblIssueBook.setOpaque(true);
		lblIssueBook.setBackground(new Color(191, 54, 12));
		lblIssueBook.setForeground(new Color(255, 255, 255));
		lblIssueBook.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblIssueBook.setBounds(0, 0, 1134, 77);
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
		label_Close.setBackground(new Color(191, 54, 12));
		label_Close.setBounds(1139, 0, 81, 77);
		panel.add(label_Close);
		
		//display image
		func.displayImage(50, 55, "/images/return_book.png", lblIssueBook);
		
		JLabel lblEnterBookId = new JLabel("Enter Book ID:");
		lblEnterBookId.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEnterBookId.setFont(new Font("Verdana", Font.PLAIN, 16));
		lblEnterBookId.setBounds(20, 98, 141, 44);
		panel.add(lblEnterBookId);
		
		JButton btn_Return = new JButton("Return");
		btn_Return.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//return a book
				int book_id = (int) spinner_bookId.getValue();
				int member_id = (int) spinner_memberId.getValue();
				String note = textArea_note.getText();
				
				SimpleDateFormat dateFormat = new SimpleDateFormat ("yyyy-MM-dd");
				
				try {
					String returnDate = dateFormat.format(dateChooser_returnDate.getDate());
					Date rtnDate = dateFormat.parse(returnDate);
					
					String issueDate = dateFormat.format(dateChooser_issueDate.getDate());
					Date issDate = dateFormat.parse(issueDate);
					
					
					if (rtnDate.before(issDate)) {//if the return date is earlier than the issue date
						JOptionPane.showMessageDialog(null, "The return date must be after the issue date");
					}
					
					else {
						issue.updateIssue(book_id, member_id, "returned", issueDate, returnDate, note);
						
						int quantity = new Book().getBookById(book_id).getQuantity(); //get the book quantity
						book.setQuantity_update(book_id, quantity+1); //update the book quantity
						
						//reset fields
						spinner_bookId.setValue(0);
						spinner_memberId.setValue(0);
						lbl_BookName.setText("Book Name");
						lbl_MemberFullName.setText("Member Full name");
					    dateChooser_issueDate.setDate(new Date());
					    dateChooser_returnDate.setDate(new Date());
					    textArea_note.setText("");
					    populateTable("");

					}
					
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Select the specific issue record");
				
				}
			}
		});
		
		btn_Return.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_Return.setBounds(20, 455, 188, 35);
		panel.add(btn_Return);
		
		JButton btn_Lost = new JButton("Lost");
		btn_Lost.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//the book is lost
				//status = lost
				//quantity -= 1
				int book_id = (int) spinner_bookId.getValue();
				int member_id = (int) spinner_memberId.getValue();
				String note = textArea_note.getText();
				
				SimpleDateFormat dateFormat = new SimpleDateFormat ("yyyy-MM-dd");
				
				try {
					//return date won't be changed
					String returnDate = dateFormat.format(dateChooser_returnDate.getDate());
					
					String issueDate = dateFormat.format(dateChooser_issueDate.getDate());
					
					issue.updateIssue(book_id, member_id, "lost", issueDate, returnDate, note);
					
					//update book quantity
					int quantity = new Book().getBookById(book_id).getQuantity(); //get the book quantity
					if (quantity == 0) {
						book.setQuantity_update(book_id, 0); //update the book quantity
					}
					else {
						book.setQuantity_update(book_id, quantity-1); //update the book quantity
						//the quantity must become 20(21-1)
					}
					
					//reset fields
					spinner_bookId.setValue(0);
					spinner_memberId.setValue(0);
					lbl_BookName.setText("Book Name");
					lbl_MemberFullName.setText("Member Full name");
				    dateChooser_issueDate.setDate(new Date());
				    dateChooser_returnDate.setDate(new Date());
				    textArea_note.setText("");
				    populateTable("");

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Select the specific issue record");
				
				}
				
			}
		});
		
		btn_Lost.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_Lost.setBounds(218, 455, 188, 35);
		panel.add(btn_Lost);
	    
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
	    
	    JLabel lbl_issueDate = new JLabel("Issue Date:");
	    lbl_issueDate.setHorizontalAlignment(SwingConstants.RIGHT);
	    lbl_issueDate.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_issueDate.setBounds(20, 247, 141, 44);
	    panel.add(lbl_issueDate);
	    
	    dateChooser_issueDate = new JDateChooser();
	    dateChooser_issueDate.setEnabled(false);
	    dateChooser_issueDate.setBounds(171, 253, 222, 30);
	    panel.add(dateChooser_issueDate);
	    
	    JLabel lbl_returnDate = new JLabel("Return Date:");
	    lbl_returnDate.setHorizontalAlignment(SwingConstants.RIGHT);
	    lbl_returnDate.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_returnDate.setBounds(20, 293, 141, 44);
	    panel.add(lbl_returnDate);
	    
	    dateChooser_returnDate = new JDateChooser();
	    dateChooser_returnDate.setBounds(171, 299, 222, 30);
	    panel.add(dateChooser_returnDate);
	    
	    spinner_bookId = new JSpinner();
	    spinner_bookId.setEnabled(false);
	    spinner_bookId.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    spinner_bookId.setBounds(171, 105, 222, 30);
	    panel.add(spinner_bookId);
	    
	    spinner_memberId = new JSpinner();
	    spinner_memberId.setEnabled(false);
	    spinner_memberId.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    spinner_memberId.setBounds(171, 182, 222, 30);
	    panel.add(spinner_memberId);
	    
	    JLabel lbl_note = new JLabel("Note:");
	    lbl_note.setHorizontalAlignment(SwingConstants.RIGHT);
	    lbl_note.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lbl_note.setBounds(20, 338, 141, 44);
	    panel.add(lbl_note);
	    
	    textArea_note = new JTextArea();
	    textArea_note.setBorder(new LineBorder(new Color(0, 0, 0)));
	    textArea_note.setBounds(171, 344, 222, 89);
	    panel.add(textArea_note);
	    
	    
	    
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
  	    table_books = new JTable(new DefaultTableModel(
  	    	new Object[][] {
  	    	},
  	    	new String[] {
  	    	}
  	    ));
  	    
  	
//	    table_books.setGridColor(Color.LIGHT_GRAY);
//	    table_books.setSelectionBackground(new Color(173, 216, 230));
//	    
//	    // Add JScrollPane to make table scrollable
//	    JScrollPane scrollPane = new JScrollPane(table_books);
//	    scrollPane.setBounds(455, 148, 755, 389);
//	    panel.add(scrollPane);
//	    
//	    table_books.setSelectionForeground(new Color (190, 45, 0));
//	    table_books.setRowHeight(30);
//	    table_books.setShowGrid(false);
//	    table_books.setBackground(new Color (248,248,248));
//	
  	    
  	    
  	    table_books.setFont(new Font("Tahoma", Font.PLAIN, 16));
  	    table_books.addMouseListener(new MouseAdapter() {
  	    	@Override
  	    	public void mouseClicked(MouseEvent e) {
  	    		//display the selected genre
  	    		//get the selected row index
  	    		int index = table_books.getSelectedRow();
  	    		
  	    		//get values
  	    		int book_id = Integer.parseInt(table_books.getValueAt(index, 0).toString());
  	    		int member_id = Integer.parseInt(table_books.getValueAt(index, 1).toString());
  	    		
  	    		Book selectedBook;
  	    		MemberAccount selectedMember;
  	    		
  	    	try {
  	    		selectedBook = book.getBookById(book_id);
  	    		//display the book title and id
  	    		spinner_bookId.setValue(selectedBook.getId());
  	    		lbl_BookName.setText(selectedBook.getName());
  	    			
  	    		selectedMember = member.getMemberById(member_id);
	    			//display the member full-name and id
  	    		spinner_memberId.setValue(selectedMember.getID());
	    			lbl_MemberFullName.setText(selectedMember.getFirstName() + " " + selectedMember.getLastName());
	    			
	    			String issued_date = table_books.getValueAt(index, 3).toString();
	  	    		String return_date = table_books.getValueAt(index, 4).toString();
	  	    		//String status = table_books.getValueAt(index, 2).toString();
	  	    		String note = table_books.getValueAt(index, 5).toString();
	
	  	    		//display the dates
	  	    		Date issueDate = new SimpleDateFormat("yyyy-MM-dd").parse(issued_date);
	  	    		dateChooser_issueDate.setDate(issueDate);
  	    			
	  	    		Date rtnDate = new SimpleDateFormat("yyyy-MM-dd").parse(return_date);
	  	    		dateChooser_returnDate.setDate(rtnDate);
  	    			
	  	    		textArea_note.setText(note);
	  	    		
	  	    		
  	    		} catch (SQLException ex) {
  	    			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, ex);
  	  		
  	    		} catch (Exception ex) {
  	    			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, ex);

  	    		}

  	    	}
  	    });
  	    
  	    //calling function to customize the table
  	    func.customTable(table_books, panel, 455, 148, 755, 389, new Color (175, 225, 175));
	    
	    
	    //calling function to customize table header row
	    func.customTableHeader(table_books, new Color (9, 121, 105), 14);
	    
	    JLabel lblSelectBookStatus = new JLabel("Select Book Status:");
	    lblSelectBookStatus.setFont(new Font("Verdana", Font.PLAIN, 16));
	    lblSelectBookStatus.setBounds(455, 98, 171, 44);
	    panel.add(lblSelectBookStatus);
	    
	    comboBox_status = new JComboBox();
	    comboBox_status.setBackground(new Color(255, 255, 255));
	    comboBox_status.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		//display data on the jtable depending on the selected value
	    		String status = comboBox_status.getSelectedItem().toString();
	    		if (status.equals("All")) {
	    			status = "";
	    		}
	    		populateTable(status);
	    	}
	    });
	    
	    comboBox_status.setModel(new DefaultComboBoxModel(new String[] {"All", "Issued", "Returned", "Lost"}));
	    comboBox_status.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    comboBox_status.setBounds(629, 105, 210, 29);
	    panel.add(comboBox_status);
	    
	    JButton btn_delete = new JButton("Delete");
	    btn_delete.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		//delete the selected issue from the database
	    		int index = table_books.getSelectedRow();
  	    		
	    		try {
	    			//get values
	  	    		int book_id = Integer.parseInt(table_books.getValueAt(index, 0).toString());
	  	    		int member_id = Integer.parseInt(table_books.getValueAt(index, 1).toString());
	  	    		String issue_date = table_books.getValueAt(index, 3).toString();
		    		
	  	    		issue.removeIssue(book_id, member_id, issue_date);
	  	    		
	  	    		//reset values
	  	    		spinner_bookId.setValue(0);
					spinner_memberId.setValue(0);
					lbl_BookName.setText("Book Name");
					lbl_MemberFullName.setText("Member Full name");
				    dateChooser_issueDate.setDate(new Date());
				    dateChooser_returnDate.setDate(new Date());
				    textArea_note.setText("");
				    populateTable("");
		    	
	    		} catch (Exception ex) {
	    			JOptionPane.showMessageDialog(null, "Select a issue record: " + ex.getMessage());
	    		}
	    		
	    	}
	    });
	    
	    btn_delete.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    btn_delete.setBounds(20, 500, 386, 35);
	    panel.add(btn_delete);
	    
	    //call populate table method
	    populateTable("");
	}
	

    //create a function to populate the jtable with genres
	public void populateTable (String status) {
		ArrayList <Issue_Book> issueList = issue.issuedBookList(status);
		
		//table columns
		String [] colNames = {"BOOK ID", "MEMBER ID", "STATUS", "ISSUED DATE", "RETURN DATE", "NOTE"};
		
		//table rows
		Object [][] rows = new Object [issueList.size()][colNames.length];
		
		for (int i = 0; i < issueList.size(); i++) {
			rows [i][0] = issueList.get(i).getBook_id();
			rows [i][1] = issueList.get(i).getMember_id();
			rows [i][2] = issueList.get(i).getStatus();
			rows [i][3] = issueList.get(i).getIssueDate();
			rows [i][4] = issueList.get(i).getReturnDate();
			rows [i][5] = issueList.get(i).getNote();
			
			
		}
		
		DefaultTableModel model = new DefaultTableModel (rows, colNames);
		table_books.setModel(model);
			
	}
	
	//function to verify the required fields
	public boolean verif() {
		return true;
	}
}
