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

public class EditBookForm extends javax.swing.JFrame {

	private JFrame frmAddNewBook;
	private JTextField ISBNtextField;
	private JTextField NAMEtextField_1;
	private JTextField AUTHORtextField_2;
	private JTextField QUANTITYtextField_3;
	private JTextField PUBLISHERtextField_4;
	private JTextField PRICEtextField_5;
	private JTextField DATERECIEVEDtextField_6;
	private JTextField BOOKDESCRIPTIONtextField;
	private JTextField GENREtextField;
	
	Book book = new Book();
	Function_class func = new Function_class();

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					EditBookForm window = new EditBookForm();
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
	public EditBookForm() {
		initialize();
		frmAddNewBook.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	public  Boolean verif() {
		if(ISBNtextField.getText().equals("") || NAMEtextField_1.getText().equals("") || AUTHORtextField_2.getText().equals("") ||
				GENREtextField.getText().equals("") || PRICEtextField_5.getText().equals("") ) {
			return false;
		}
		else {
			return true;
		}
	}
	
	
	
	private void initialize() {
		frmAddNewBook = new JFrame();
	    frmAddNewBook.setUndecorated(true);
	    frmAddNewBook.setFont(new Font("Dialog", Font.BOLD, 30));
	    frmAddNewBook.setAlwaysOnTop(false);
	    frmAddNewBook.setBackground(new Color(0, 0, 0));
	    frmAddNewBook.getContentPane().setFont(new Font("Century Gothic", Font.BOLD, 12));
	    frmAddNewBook.getContentPane().setLayout(null);
	    
	    // Set size before centering
	    frmAddNewBook.setBounds(100, 100, 703, 417);

		frmAddNewBook.setLocationRelativeTo(null);
		
		JLabel lblISBN = new JLabel("ISBN :");
		lblISBN.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblISBN.setBounds(27, 84, 46, 14);
		frmAddNewBook.getContentPane().add(lblISBN);
		
		JLabel lblName = new JLabel("Name :");
		lblName.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblName.setBounds(27, 119, 46, 14);
		frmAddNewBook.getContentPane().add(lblName);
		
		JLabel lblAuthor = new JLabel("Author :");
		lblAuthor.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblAuthor.setBounds(27, 144, 46, 14);
		frmAddNewBook.getContentPane().add(lblAuthor);
		
		JLabel lblGenre = new JLabel("Genre :");
		lblGenre.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblGenre.setBounds(27, 186, 46, 14);
		frmAddNewBook.getContentPane().add(lblGenre);
		
		JLabel lblQuantity = new JLabel("Quantity :");
		lblQuantity.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblQuantity.setBounds(27, 221, 65, 14);
		frmAddNewBook.getContentPane().add(lblQuantity);
		
		JLabel lblPublisher = new JLabel("Publisher :");
		lblPublisher.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblPublisher.setBounds(27, 253, 65, 14);
		frmAddNewBook.getContentPane().add(lblPublisher);
		
		JLabel lblPrice = new JLabel("Price :");
		lblPrice.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblPrice.setBounds(27, 284, 46, 14);
		frmAddNewBook.getContentPane().add(lblPrice);
		
		JLabel lblDateRecieved = new JLabel("Date Recieved :");
		lblDateRecieved.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblDateRecieved.setBounds(27, 313, 106, 14);
		frmAddNewBook.getContentPane().add(lblDateRecieved);
		
		JLabel lblBookDescription = new JLabel("Book Description :");
		lblBookDescription.setFont(new Font("Century Gothic", Font.BOLD, 12));
		lblBookDescription.setBounds(443, 84, 129, 14);
		frmAddNewBook.getContentPane().add(lblBookDescription);
		
		ISBNtextField = new JTextField();
		ISBNtextField.setBounds(83, 82, 113, 20);
		frmAddNewBook.getContentPane().add(ISBNtextField);
		ISBNtextField.setColumns(10);
		
		NAMEtextField_1 = new JTextField();
		NAMEtextField_1.setColumns(10);
		NAMEtextField_1.setBounds(83, 117, 235, 20);
		frmAddNewBook.getContentPane().add(NAMEtextField_1);
		
		AUTHORtextField_2 = new JTextField();
		AUTHORtextField_2.setColumns(10);
		AUTHORtextField_2.setBounds(83, 148, 212, 20);
		frmAddNewBook.getContentPane().add(AUTHORtextField_2);
		
		QUANTITYtextField_3 = new JTextField();
		QUANTITYtextField_3.setColumns(10);
		QUANTITYtextField_3.setBounds(102, 221, 113, 20);
		frmAddNewBook.getContentPane().add(QUANTITYtextField_3);
		
		PUBLISHERtextField_4 = new JTextField();
		PUBLISHERtextField_4.setColumns(10);
		PUBLISHERtextField_4.setBounds(102, 251, 186, 20);
		frmAddNewBook.getContentPane().add(PUBLISHERtextField_4);
		
		PRICEtextField_5 = new JTextField();
		PRICEtextField_5.setColumns(10);
		PRICEtextField_5.setBounds(83, 282, 113, 20);
		frmAddNewBook.getContentPane().add(PRICEtextField_5);
		
		DATERECIEVEDtextField_6 = new JTextField();
		DATERECIEVEDtextField_6.setColumns(10);
		DATERECIEVEDtextField_6.setBounds(131, 311, 113, 20);
		frmAddNewBook.getContentPane().add(DATERECIEVEDtextField_6);
		
		BOOKDESCRIPTIONtextField = new JTextField();
		BOOKDESCRIPTIONtextField.setBounds(441, 106, 235, 93);
		frmAddNewBook.getContentPane().add(BOOKDESCRIPTIONtextField);
		BOOKDESCRIPTIONtextField.setColumns(10);
		
		JButton EditBookbtnNewButton = new JButton("Edit Book");
		EditBookbtnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				if(!verif()) {
					
					JOptionPane.showMessageDialog(null, "one or more fields are empty","Empty data",2);
				}else {
					try {
						//add a new book
						//get values
						String ISBN = ISBNtextField.getText();
						String name = NAMEtextField_1.getText();
						String author = AUTHORtextField_2.getText();
						String genre = GENREtextField.getText();
						String publisher = PUBLISHERtextField_4.getText();
						String book_Description = BOOKDESCRIPTIONtextField.getText();
						Integer quantity = Integer.parseInt(QUANTITYtextField_3.getText());
						String date_received = DATERECIEVEDtextField_6.getText();
						Double price = Double.parseDouble(PRICEtextField_5.getText());
						
						book.editBook(ISBN, name, author, genre, quantity, publisher, price, date_received, book_Description);
						
					}catch(NumberFormatException ex) {
						JOptionPane.showMessageDialog(null, "You enter wrong data in number field","Wrong data",2);
					}catch(NullPointerException ex) {
						JOptionPane.showMessageDialog(null, "You need to select date","Select date",2);
					}
						
					}
				}
						
			
		});
		EditBookbtnNewButton.setBounds(280, 366, 180, 23);
		frmAddNewBook.getContentPane().add(EditBookbtnNewButton);
		
		JButton CancelbtnCancel = new JButton("Cancel");
		CancelbtnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ISBNtextField.setText("");
				NAMEtextField_1.setText("");
				AUTHORtextField_2.setText("");
				GENREtextField.setText("");
				PUBLISHERtextField_4.setText("");
				QUANTITYtextField_3.setText("");
				PRICEtextField_5.setText("");
				DATERECIEVEDtextField_6.setText("");
				BOOKDESCRIPTIONtextField.setText("");
				frmAddNewBook.dispose();
			}
		});
		
		CancelbtnCancel.setBounds(481, 366, 180, 23);
		frmAddNewBook.getContentPane().add(CancelbtnCancel);
		
		
		JLabel lblNewLabel = new JLabel("Edit New Book",JLabel.CENTER);
		lblNewLabel.setForeground(new Color(0, 0, 102));
		lblNewLabel.setBackground(new Color(102, 102, 153));
		lblNewLabel.setOpaque(true);
		lblNewLabel.setFont(new Font("Century Gothic", Font.BOLD, 25));
		lblNewLabel.setBounds(0, 0, 622, 60);
		frmAddNewBook.getContentPane().add(lblNewLabel);
		
		//display image
		func.displayImage(48, 48, "/images/edit_book.png", lblNewLabel);
		
		GENREtextField = new JTextField();
		GENREtextField.setBounds(83, 184, 174, 20);
		frmAddNewBook.getContentPane().add(GENREtextField);
		GENREtextField.setColumns(10);
		
		JButton btnClear = new JButton("Clear");
		btnClear.setBounds(83, 366, 180, 23);
		frmAddNewBook.getContentPane().add(btnClear);
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ISBNtextField.setText("");
				NAMEtextField_1.setText("");
				AUTHORtextField_2.setText("");
				GENREtextField.setText("");
				PUBLISHERtextField_4.setText("");
				QUANTITYtextField_3.setText("");
				PRICEtextField_5.setText("");
				DATERECIEVEDtextField_6.setText("");
				BOOKDESCRIPTIONtextField.setText("");
			}
		});
		
		
		//close window
		JLabel lblX = new JLabel("X", SwingConstants.CENTER);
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
		lblX.setBounds(627, 0, 76, 60);
		frmAddNewBook.getContentPane().add(lblX);
		
		JButton SearchbtnNewButton = new JButton("Search by ISBN ");
		SearchbtnNewButton.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
		SearchbtnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				try {
					String ISBN = ISBNtextField.getText();
					Book selectedBook = book.getBookByISBN(ISBN);
					
					if (selectedBook != null) {
					
						ISBNtextField.setText(selectedBook.getISBN());
						NAMEtextField_1.setText(selectedBook.getName());
						AUTHORtextField_2.setText(selectedBook.getAuthor());
						GENREtextField.setText(selectedBook.getGenre());
						PUBLISHERtextField_4.setText(selectedBook.getPublisher());
						QUANTITYtextField_3.setText(String.valueOf(selectedBook.getQuantity()));
						PRICEtextField_5.setText(Double.toString(selectedBook.getPrice()));
						DATERECIEVEDtextField_6.setText(selectedBook.getDate_Recieved());
						BOOKDESCRIPTIONtextField.setText(selectedBook.getBook_Description());
					}
					
					else
					{
						JOptionPane.showMessageDialog(null,"No Book With This ISBN Is Found ", "Book not found",3);
					}
					
				}catch(Exception ex) {
					JOptionPane.showMessageDialog(null, "Enter a valid ISBN","Invalid ISBN",2);
				}
				
				
				
			}
		});
		SearchbtnNewButton.setBounds(206, 77, 202, 28);
		frmAddNewBook.getContentPane().add(SearchbtnNewButton);
		frmAddNewBook.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		
	}
}
