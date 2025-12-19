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
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import classes.Function_class;
import classes.MemberAccount;

public class MembersListForm extends javax.swing.JFrame {

    private JFrame frame;
    private JTextField jField_value;
    private JLabel lblsearchvalue;
    private JLabel Jlabel_members;
    private JTable table_Member;

    // Declare labels at the class level
    private JLabel lblFullName;
    private JLabel lblPhoneNo;
    private JLabel lblEmail;
    private JLabel lblGender;

    MemberAccount member = new MemberAccount();
    Function_class func = new Function_class();



    public MembersListForm() {
        initialize();
        frame.setVisible(true);

        // Customize the JTable
        func.customTable1(table_Member, new Color(190, 45, 0));

        // Customize the JTable header
        func.customTableHeader(table_Member, new Color(36, 37, 42), 16);

        // Populate the JTable with member data
        populateJtableWithMembers("");
    }

    private void initialize() {
        frame = new JFrame();
        frame.setUndecorated(true);
        frame.getContentPane().setBackground(new Color(255, 255, 255));
        frame.setBounds(100, 100, 1020, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(null);

        JLabel lblCrossx = new JLabel("x");
        lblCrossx.setVerticalAlignment(SwingConstants.TOP);
        lblCrossx.setBounds(964, -1, 56, 56);
        lblCrossx.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        lblCrossx.setHorizontalAlignment(SwingConstants.CENTER);
        lblCrossx.setOpaque(true);
        lblCrossx.setForeground(new Color(255, 255, 255));
        lblCrossx.setBackground(new Color(0, 170, 170));
        lblCrossx.setFont(new Font("Segoe UI", Font.BOLD, 34));
        frame.getContentPane().add(lblCrossx);

        lblCrossx.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Close the form
                frame.dispose();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // Change the label's background or text color when hovered
                lblCrossx.setForeground(Color.RED); // Changes text color to red on hover
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Revert to original color when mouse exits
                lblCrossx.setForeground(Color.white); // Reverts text color back to white
            }
        });

        JLabel lblMemberList = new JLabel("Members List ");
        lblMemberList.setBounds(0, 0, 954, 56);
        lblMemberList.setOpaque(true);
        lblMemberList.setHorizontalAlignment(SwingConstants.CENTER);
        lblMemberList.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblMemberList.setForeground(new Color(255, 255, 255));
        lblMemberList.setBackground(new Color(0, 170, 170));
        frame.getContentPane().add(lblMemberList);

        //display image
      	func.displayImage(50, 50, "/images/member_list.png", lblMemberList);

        jField_value = new JTextField();
        jField_value.setBounds(111, 66, 510, 19);
        frame.getContentPane().add(jField_value);
        jField_value.setColumns(10);

        lblsearchvalue = new JLabel("Value to Search:");
        lblsearchvalue.setBounds(10, 67, 98, 13);
        lblsearchvalue.setFont(new Font("Tahoma", Font.BOLD, 12));
        frame.getContentPane().add(lblsearchvalue);

        table_Member = new JTable();
        table_Member.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table_Member.setBounds(20, 105, 718, 341);
        frame.getContentPane().add(table_Member);

        // Add JScrollPane to hold the table and display the headers
        JScrollPane scrollPane = new JScrollPane(table_Member);
        scrollPane.setBounds(10, 105, 718, 341);
        frame.getContentPane().add(scrollPane);

        // Initialize the labels
        lblFullName = new JLabel("Full Name:");
        lblFullName.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblFullName.setBounds(738, 167, 272, 24);
        frame.getContentPane().add(lblFullName);

        lblPhoneNo = new JLabel("Phone No:");
        lblPhoneNo.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblPhoneNo.setBounds(738, 201, 272, 24);
        frame.getContentPane().add(lblPhoneNo);

        lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblEmail.setBounds(738, 239, 272, 21);
        frame.getContentPane().add(lblEmail);

        lblGender = new JLabel("Gender:");
        lblGender.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblGender.setBounds(738, 270, 272, 24);
        frame.getContentPane().add(lblGender);

        table_Member.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    Integer rowIndex = table_Member.getSelectedRow();
                    Integer ID = Integer.parseInt(table_Member.getModel().getValueAt(rowIndex, 0).toString());
                    MemberAccount SelectedMember = member.getMemberById(ID);

                    if (SelectedMember != null) {
                        lblFullName.setText(SelectedMember.getFirstName() + " " + SelectedMember.getLastName());
                        lblPhoneNo.setText(SelectedMember.getPhoneNo());
                        lblEmail.setText(SelectedMember.getEmail());
                        lblGender.setText(SelectedMember.getGender());
                    } else {
                        JOptionPane.showMessageDialog(null, "No Member With This ID Is Found", "Invalid ID", 3);
                    }
                } catch (SQLException | NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Enter a Valid Member ID", "Invalid ID", 3);
                }
            }
        });

        JButton btnsearchButton = new JButton("Search ");
        btnsearchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String Value = jField_value.getText();
                String query = "SELECT * FROM member WHERE firstName LIKE'%" + Value + "%' or lastName LIKE '%" + Value + "%'";
                populateJtableWithMembers(query);
            }
        });
        btnsearchButton.setFont(new Font("Tahoma", Font.BOLD, 11));
        btnsearchButton.setBounds(631, 65, 97, 21);
        frame.getContentPane().add(btnsearchButton);
    }

    public void populateJtableWithMembers(String query) {
        ArrayList<classes.MemberAccount> membersList = member.membersList(query);
        String[] colNames = { "ID", "F-Name", "L-Name", "PhoneNo", "Email", "Gender" };
        Object[][] rows = new Object[membersList.size()][colNames.length];

        for (int i = 0; i < membersList.size(); i++) {
            rows[i][0] = membersList.get(i).getID();
            rows[i][1] = membersList.get(i).getFirstName();
            rows[i][2] = membersList.get(i).getLastName();
            rows[i][3] = membersList.get(i).getPhoneNo();
            rows[i][4] = membersList.get(i).getEmail();
            rows[i][5] = membersList.get(i).getGender();
        }

        DefaultTableModel model = new DefaultTableModel(rows, colNames);
        table_Member.setModel(model);
    }
}
