package forms;

import java.awt.EventQueue;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Cursor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import classes.Function_class;


public class DashboardForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel_DashboardLogo;
	private JLabel panel_3_label; 
	private JPanel panel_menu;
	private JLabel label_bookCount;
	private JLabel label_memberCount;
	public JButton btn_manageUser;
	public JLabel lblNewLabel_Circulation;
	public JButton btn_issueBook;
	public JButton btn_returnBook;
	public JLabel lbl_welcomeUser;
	Function_class func = new Function_class();
	
	//the button border
	Border buttonBorder1 = BorderFactory.createMatteBorder(1, 1, 1, 1, Color.white);
	Border buttonBorderO = BorderFactory.createMatteBorder(1, 1, 1, 1, new Color(36, 37, 42));
	
	
//comment the main method so it can't be run by it's own
//	/**
//	 * Launch the application.
//	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					DashboardForm frame = new DashboardForm();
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
	public DashboardForm() {
		setTitle("Library Management System");
		setBackground(new Color(255, 255, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1389, 733);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		//center the form
		this.setLocationRelativeTo(null);

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(0, 0, 1375, 696);
		contentPane.add(panel);
		panel.setLayout(null);
		
		panel_menu = new JPanel();
		panel_menu.setBackground(new Color(36, 37, 42));
		panel_menu.setBounds(0, 0, 249, 707);
		panel.add(panel_menu);
		panel_menu.setLayout(null);
		
		JPanel panel_header = new JPanel();
		panel_header.setBackground(new Color(1, 50, 67));
		panel_header.setBounds(0, 0, 265, 96);
		panel_menu.add(panel_header);
		panel_header.setLayout(null);
		
		//add a border to the panel header
		Border panelHeaderBorder = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.white);
		panel_header.setBorder(panelHeaderBorder);
		
		lblNewLabel_DashboardLogo = new JLabel("New label");
		lblNewLabel_DashboardLogo.setBounds(10, 10, 82, 76);
		panel_header.add(lblNewLabel_DashboardLogo);
		
		
		JLabel lblNewLabel = new JLabel("Library");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 36));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(102, 26, 139, 44);
		panel_header.add(lblNewLabel);
		
		JLabel lblNewLabel_manageBooks = new JLabel("Manage Books");
		lblNewLabel_manageBooks.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_manageBooks.setForeground(new Color(255, 255, 255));
		lblNewLabel_manageBooks.setBounds(10, 110, 229, 43);
		panel_menu.add(lblNewLabel_manageBooks);
		
		JButton btn_addBook = new JButton("Add Book");
		btn_addBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show the add book form
				AddBookForm book1 = new AddBookForm();
				book1.setVisible(true);
			}
		});
		
		btn_addBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_addBook.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_addBook.setContentAreaFilled(false);
		btn_addBook.setForeground(new Color(255, 255, 255));
		btn_addBook.setBounds(0, 153, 239, 30);
		panel_menu.add(btn_addBook);
		
		JButton btn_editBook = new JButton("Edit Book");
		btn_editBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show edit book form
				EditBookForm book2 = new EditBookForm();
				book2.setVisible(true);
			}
		});
		
		btn_editBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_editBook.setForeground(Color.WHITE);
		btn_editBook.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_editBook.setContentAreaFilled(false);
		btn_editBook.setBounds(0, 183, 239, 30);
		panel_menu.add(btn_editBook);
		
		JButton btn_deleteBook = new JButton("Delete Book");
		btn_deleteBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show delete book form
				DeleteBookForm book3 = new DeleteBookForm();
				book3.setVisible(true);
			}
		});
		
		btn_deleteBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_deleteBook.setForeground(Color.WHITE);
		btn_deleteBook.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_deleteBook.setContentAreaFilled(false);
		btn_deleteBook.setBounds(0, 213, 239, 30);
		panel_menu.add(btn_deleteBook);
		
		JButton btn_listBook = new JButton("Book List");
		btn_listBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show book list
				BookListForm book4 = new BookListForm();
				book4.setVisible(true);
			}
		});
		
		btn_listBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_listBook.setForeground(Color.WHITE);
		btn_listBook.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_listBook.setContentAreaFilled(false);
		btn_listBook.setBounds(0, 243, 239, 30);
		panel_menu.add(btn_listBook);
		
		JPanel panel_content1 = new JPanel();
		panel_content1.setBackground(new Color(236, 145, 53));
		panel_content1.setBounds(301, 63, 300, 190);
		panel.add(panel_content1);
		panel_content1.setLayout(null);
		
		JPanel panel_content_bookCount_header = new JPanel();
		panel_content_bookCount_header.setBackground(new Color(210, 115, 19));
		panel_content_bookCount_header.setBounds(0, 0, 300, 60);
		panel_content1.add(panel_content_bookCount_header);
		panel_content_bookCount_header.setLayout(null);
		
		//adding border to content header 1
		Border panelHeader_content1_Border = BorderFactory.createMatteBorder(0, 0, 3, 0, Color.white);
		panel_content_bookCount_header.setBorder(panelHeader_content1_Border);
		
		JLabel lblNewLabel_1 = new JLabel("Books");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("SansSerif", Font.BOLD, 24));
		lblNewLabel_1.setBounds(10, 10, 267, 40);
		panel_content_bookCount_header.add(lblNewLabel_1);
		
		label_bookCount = new JLabel("0");
		label_bookCount.setHorizontalAlignment(SwingConstants.CENTER);
		label_bookCount.setForeground(Color.WHITE);
		label_bookCount.setFont(new Font("SansSerif", Font.BOLD, 36));
		label_bookCount.setBounds(82, 110, 136, 40);
		panel_content1.add(label_bookCount);
		
		JPanel panel_content2 = new JPanel();
		panel_content2.setBackground(new Color(88, 115, 239));
		panel_content2.setLayout(null);
		panel_content2.setBounds(666, 63, 300, 190);
		panel.add(panel_content2);
		
		JPanel panel_content_memberCount_header = new JPanel();
		panel_content_memberCount_header.setBackground(new Color(21, 55, 217));
		panel_content_memberCount_header.setLayout(null);
		panel_content_memberCount_header.setBounds(0, 0, 300, 60);
		panel_content2.add(panel_content_memberCount_header);
		
		//adding border to content header 2
		Border panelHeader_content2_Border = BorderFactory.createMatteBorder(0, 0, 3, 0, Color.white);
		panel_content_memberCount_header.setBorder(panelHeader_content2_Border);
		
		JLabel lblNewLabel_1_1 = new JLabel("Members");
		lblNewLabel_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1.setFont(new Font("SansSerif", Font.BOLD, 24));
		lblNewLabel_1_1.setBounds(10, 10, 267, 40);
		panel_content_memberCount_header.add(lblNewLabel_1_1);
		
		label_memberCount = new JLabel("0");
		label_memberCount.setHorizontalAlignment(SwingConstants.CENTER);
		label_memberCount.setForeground(Color.WHITE);
		label_memberCount.setFont(new Font("SansSerif", Font.BOLD, 36));
		label_memberCount.setBounds(82, 110, 136, 40);
		panel_content2.add(label_memberCount);
		
		JPanel panel_content3 = new JPanel();
		panel_content3.setBackground(new Color(255, 255, 255));
		panel_content3.setLayout(null);
		panel_content3.setBounds(1035, 33, 300, 220);
		panel.add(panel_content3);
		
		panel_3_label = new JLabel("");
		panel_3_label.setBounds(0, 30, 300, 190);
		panel_content3.add(panel_3_label);
		
		JPanel panel_large = new JPanel();
		panel_large.setLayout(null);
		panel_large.setBackground(new Color(11, 102, 35));
		panel_large.setBounds(301, 277, 1035, 394);
		panel.add(panel_large);
		
		JPanel panel_large_header = new JPanel();
		panel_large_header.setLayout(null);
		panel_large_header.setBackground(new Color(9, 74, 27));
		panel_large_header.setBounds(0, 0, 1034, 60);
		panel_large.add(panel_large_header);
		
		//adding border to large content header 2
		Border panelHeader_large_border = BorderFactory.createMatteBorder(0, 0, 3, 0, Color.white);
		panel_large_header.setBorder(panelHeader_large_border);
		
		JLabel lbllargepanel = new JLabel("Latest Books Added");
		lbllargepanel.setForeground(Color.WHITE);
		lbllargepanel.setFont(new Font("SansSerif", Font.BOLD, 24));
		lbllargepanel.setBounds(10, 10, 339, 40);
		panel_large_header.add(lbllargepanel);
		
		JLabel lbl_image1 = new JLabel("New label");
		lbl_image1.setOpaque(true);
		lbl_image1.setBackground(Color.CYAN);
		lbl_image1.setBounds(25, 110, 185, 223);
		panel_large.add(lbl_image1);
		
		JLabel lbl_image2 = new JLabel("New label");
		lbl_image2.setOpaque(true);
		lbl_image2.setBounds(225, 110, 185, 223);
		panel_large.add(lbl_image2);
		
		JLabel lbl_image3 = new JLabel("New label");
		lbl_image3.setOpaque(true);
		lbl_image3.setBounds(425, 110, 185, 223);
		panel_large.add(lbl_image3);
		
		JLabel lbl_image4 = new JLabel("New label");
		lbl_image4.setOpaque(true);
		lbl_image4.setBounds(625, 110, 185, 223);
		panel_large.add(lbl_image4);
		
		JLabel lbl_image5 = new JLabel("New label");
		lbl_image5.setOpaque(true);
		lbl_image5.setBounds(825, 110, 185, 223);
		panel_large.add(lbl_image5);
		
		//display menu icon
		func.displayImage(lblNewLabel_DashboardLogo.getWidth(), lblNewLabel_DashboardLogo.getHeight(), "/images/Dashboard_logo.png", lblNewLabel_DashboardLogo);
		
		JLabel lblNewLabel_manageMembers = new JLabel("Manage Members");
		lblNewLabel_manageMembers.setForeground(Color.WHITE);
		lblNewLabel_manageMembers.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_manageMembers.setBounds(10, 279, 229, 43);
		panel_menu.add(lblNewLabel_manageMembers);
		
		JButton btn_addMember = new JButton("Add Member");
		btn_addMember.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_addMember.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show add member form
				AddMemberForm member1 = new AddMemberForm();
				member1.setVisible(true);
			}
		});
		
		btn_addMember.setForeground(Color.WHITE);
		btn_addMember.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_addMember.setContentAreaFilled(false);
		btn_addMember.setBounds(0, 322, 239, 30);
		panel_menu.add(btn_addMember);
		
		JButton btn_editMember = new JButton("Edit Member");
		btn_editMember.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_editMember.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show edit member form
				EditMemberForm member2 = new EditMemberForm();
				member2.setVisible(true);
			}
		});
		
		btn_editMember.setForeground(Color.WHITE);
		btn_editMember.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_editMember.setContentAreaFilled(false);
		btn_editMember.setBounds(0, 352, 239, 30);
		panel_menu.add(btn_editMember);
		
		JButton btn_deleteMember = new JButton("Delete Member");
		btn_deleteMember.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_deleteMember.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show delete member form
				DeleteMemberForm member3 = new DeleteMemberForm();
				member3.setVisible(true);
			}
		});
		
		btn_deleteMember.setForeground(Color.WHITE);
		btn_deleteMember.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_deleteMember.setContentAreaFilled(false);
		btn_deleteMember.setBounds(0, 382, 239, 30);
		panel_menu.add(btn_deleteMember);
		
		JButton btn_listMember = new JButton("Member List");
		btn_listMember.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_listMember.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show member list
				MembersListForm member4 = new MembersListForm();
				member4.setVisible(true);
			}
		});
		
		btn_listMember.setForeground(Color.WHITE);
		btn_listMember.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_listMember.setContentAreaFilled(false);
		btn_listMember.setBounds(0, 412, 239, 30);
		panel_menu.add(btn_listMember);
		
		lblNewLabel_Circulation = new JLabel("Circulation");
		lblNewLabel_Circulation.setForeground(Color.WHITE);
		lblNewLabel_Circulation.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_Circulation.setBounds(10, 452, 229, 43);
		panel_menu.add(lblNewLabel_Circulation);
		
		btn_issueBook = new JButton("Issue Book");
		btn_issueBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show issue book form
				IssueBookForm issueBook = new IssueBookForm();
				issueBook.setVisible(true);
			}
		});
		
		btn_issueBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_issueBook.setForeground(Color.WHITE);
		btn_issueBook.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_issueBook.setContentAreaFilled(false);
		btn_issueBook.setBounds(0, 495, 239, 30);
		panel_menu.add(btn_issueBook);
		
		btn_returnBook = new JButton("Return Book");
		btn_returnBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show return book form
				ReturnBookForm rtnBook = new ReturnBookForm();
				rtnBook.setVisible(true);
			}
		});
		
		btn_returnBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_returnBook.setForeground(Color.WHITE);
		btn_returnBook.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btn_returnBook.setContentAreaFilled(false);
		btn_returnBook.setBounds(0, 525, 239, 30);
		panel_menu.add(btn_returnBook);
		
		btn_manageUser = new JButton("Manage User");
		btn_manageUser.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//show manage user form (show only for user type - admin) 
				ManageUserForm mgUser = new ManageUserForm();
				mgUser.setVisible(true);
			}
		});
		
		btn_manageUser.setHorizontalAlignment(SwingConstants.LEADING);
		btn_manageUser.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn_manageUser.setForeground(Color.WHITE);
		btn_manageUser.setFont(new Font("Tahoma", Font.PLAIN, 22));
		btn_manageUser.setContentAreaFilled(false);
		btn_manageUser.setBounds(10, 568, 229, 43);
		panel_menu.add(btn_manageUser);

		//display dahsboard image in main panel
		func.displayImage(panel_3_label.getWidth(), panel_3_label.getHeight(), "/images/Dashboard_pic.png", panel_3_label);
		
		//border for menu buttons
		addBorders();
		
		//the hover effect
		buttonHoverEffect();
		
		//display count data
		displayCount();
		
		//display book covers in the bootom
		func.displayImage(lbl_image1.getWidth(), lbl_image1.getHeight(), "/images/book_cover1.jpg", lbl_image1);
		func.displayImage(lbl_image2.getWidth(), lbl_image2.getHeight(), "/images/book_cover2.jpg", lbl_image2);
		func.displayImage(lbl_image3.getWidth(), lbl_image3.getHeight(), "/images/book_cover3.jpg", lbl_image3);
		func.displayImage(lbl_image4.getWidth(), lbl_image4.getHeight(), "/images/book_cover4.jpg", lbl_image4);
		func.displayImage(lbl_image5.getWidth(), lbl_image5.getHeight(), "/images/book_cover5.jpg", lbl_image5);
		
		lbl_welcomeUser = new JLabel("Welcome username");
		lbl_welcomeUser.setFont(new Font("SansSerif", Font.BOLD, 16));
		lbl_welcomeUser.setBounds(301, 22, 300, 31);
		panel.add(lbl_welcomeUser);
		
		/*
		//create the jlabels array to display the book covers
		JLabel [] labels_tab = new JLabel [5];
		
		classes.Book book = new Book ();
		//add the jlabels to the labels_tab
		labels_tab[0] = lbl_image1;
		labels_tab[1] = lbl_image2;
		labels_tab[2] = lbl_image3;
		labels_tab[3] = lbl_image4;
		labels_tab[4] = lbl_image5;
		
		//display the images
		book.displayBookCover (labels_tab);
		*/
	}
	
		//function to add border to all the button in the panel menu
		public void addBorders() {
			Component[] comps = panel_menu.getComponents();
			
			for (Component comp: comps) {
				//check if the component is a button
				if (comp instanceof JButton) {
					JButton button = (JButton) comp;
					//border for buttons to be displayed
					button.setBorder(buttonBorderO);
				}
			}
		}
		
		//function to add a hover effect on the menu buttons
		public void buttonHoverEffect () {
			//get all the components in the jpanel menu
			Component[] comps = panel_menu.getComponents();
			
			for (Component comp: comps) {
				//check if the component is a button
				if (comp instanceof JButton) {
					JButton button = (JButton) comp;
					
					//add the action to the button
					button.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseEntered (MouseEvent evt) {
							button.setBorder(buttonBorder1);
						}
						
						@Override
						public void mouseExited (MouseEvent evt) {
							button.setBorder(buttonBorderO);
						}
					});
				}
			}
		}
		
		//function to display count in dashboard
		public void displayCount () {
		//int total = func.countData("table");	
			label_bookCount.setText(String.valueOf(func.countData("books")));
			label_memberCount.setText(String.valueOf(func.countData("member")));
			
		}
}
