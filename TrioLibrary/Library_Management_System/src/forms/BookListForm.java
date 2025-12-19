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
import javax.swing.table.DefaultTableModel;

import classes.Book;
import classes.Function_class;

import javax.swing.JScrollPane;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JTable;

public class BookListForm extends javax.swing.JFrame {
	
	
	
	private JFrame frmAddNewBook;
	
	Book book = new Book();
	Function_class func = new Function_class();
	private JTable table;
	private JTable table_Book;

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					BookListForm window = new BookListForm();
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
	public BookListForm() {
		initialize();
		frmAddNewBook.setVisible(true);
		 // Customize the JTable
        func.customTable1 (table_Book, new Color(190, 45, 0));

        // Customize the JTable header
        func.customTableHeader(table_Book, new Color(36, 37, 42), 16);

        // Populate the JTable with member data
        populateJtableWithBook("");
		
	}
	
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmAddNewBook = new JFrame();
	    frmAddNewBook.setUndecorated(true);  
	    frmAddNewBook.getContentPane().setBackground(new Color (255,255,255));
	    frmAddNewBook.setBounds(100, 100, 872, 497);
		frmAddNewBook.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    
		frmAddNewBook.setAlwaysOnTop(false);
	    frmAddNewBook.setResizable(true);
	    
	    frmAddNewBook.setLocationRelativeTo(null);
		frmAddNewBook.getContentPane().setLayout(null);

	    JLabel lblNewLabel = new JLabel(" Book List", JLabel.CENTER);
	    lblNewLabel.setBounds(0, 0, 786, 60);
	    lblNewLabel.setForeground(new Color(0, 0, 102));
	    lblNewLabel.setBackground(new Color(102, 102, 153));
	    lblNewLabel.setOpaque(true);
	    lblNewLabel.setFont(new Font("Century Gothic", Font.BOLD, 25));
	    frmAddNewBook.getContentPane().add(lblNewLabel);

		//display image
		func.displayImage(60, 60, "/images/book_list.png", lblNewLabel);

	    JLabel lblX = new JLabel("X", SwingConstants.CENTER);
	    lblX.setBounds(796, 0, 76, 60);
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

	    // Set up the JTable within a JScrollPane
	    table_Book = new JTable();
	    JScrollPane scrollPane = new JScrollPane(table_Book); // Wrap table inside a JScrollPane
	    scrollPane.setBounds(10, 106, 852, 365); // Set bounds for the JScrollPane, not the table itself
	    frmAddNewBook.getContentPane().add(scrollPane); // Add JScrollPane to the content pane
	    frmAddNewBook.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	}

	
	  public void populateJtableWithBook(String query) {
	        ArrayList<Book> BookList = book.BookList(query);
	        String[] colNames = { "ISBN", "Name", "Author", "Genre", "Quantity", "Publisher","Price","Date_Recieved","Book_Description" };
	        Object[][] rows = new Object[BookList.size()][colNames.length];

	        for (int i = 0; i < BookList.size(); i++) {
	            rows[i][0] = BookList.get(i).getISBN();
	            rows[i][1] = BookList.get(i).getName();
	            rows[i][2] = BookList.get(i).getAuthor();
	            rows[i][3] = BookList.get(i).getGenre();
	            rows[i][4] = BookList.get(i).getQuantity();
	            rows[i][5] = BookList.get(i).getPublisher();
	            rows[i][6] = BookList.get(i).getPrice();
	            rows[i][7] = BookList.get(i).getDate_Recieved();
	            rows[i][8] = BookList.get(i).getBook_Description();
	        }

	        DefaultTableModel model = new DefaultTableModel(rows, colNames);
	        table_Book.setModel(model);
	    }
	
	
	
}
