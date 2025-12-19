package classes;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.sql.Statement;

public class Function_class {
	
	//function to display the image in jlabel
	public void displayImage(int width, int height, String imagePath, JLabel label) {
		//get the image
		ImageIcon imgIco = new ImageIcon (getClass().getResource(imagePath));
		//make the image fit in the jlabel
		Image image = imgIco.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
		
		//set the image into the jlabel
		label.setIcon(new ImageIcon (image));
	}
	
	//function to return a resultSet
	public ResultSet getData(String query) {
		
		PreparedStatement ps;
		ResultSet rs = null;
				
		try {
			ps = DB.getConnection().prepareStatement(query);
			rs = ps.executeQuery();
			
		} catch (SQLException e) {
			Logger.getLogger(Function_class.class.getName()).log(Level.SEVERE, null, e);
		
		}
		
		return rs;
	}
	
	// Function to customize the table (without adding to a panel)
    public void customTable1 (JTable table, Color color) {
        table.setGridColor(Color.LIGHT_GRAY);
        table.setSelectionBackground(color); 
        table.setSelectionForeground(Color.WHITE);
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setBackground(new Color(248, 248, 248));
    }
	
	//function to customize the table
	public void customTable (JTable table, JPanel panel, int x, int y, int width, int height, Color color) {
		// Customize JTable
	    table.setGridColor(Color.LIGHT_GRAY);
	    table.setSelectionBackground(color);
	    
	    // Add JScrollPane to make table scrollable
	    JScrollPane scrollPane = new JScrollPane(table);
	    scrollPane.setBounds(x, y, width, height);
	    panel.add(scrollPane);
	    
	    table.setSelectionForeground(new Color (190, 45, 0));
	    table.setRowHeight(30);
	    table.setShowGrid(false);
	    table.setBackground(new Color (248,248,248));
	    
	}
	
	//function to customize the table header
	public void customTableHeader (JTable table, Color color, Integer font_Size) {
		table.getTableHeader().setBackground(color);
	    table.getTableHeader().setForeground(Color.white);
	    table.getTableHeader().setFont(new Font ("Verdana",Font.BOLD,font_Size));
	    table.getTableHeader().setOpaque(false);
	}
	
	//function to count the number of data
	public int countData (String tableName) {
		int total = 0;
		ResultSet rs;
		Statement st;
		
		try {
			st = DB.getConnection().createStatement();
			rs = st.executeQuery("SELECT COUNT(*) as total FROM " + tableName + ";");
			
			if (rs.next()) {
				total = rs.getInt("total");
			}
		
		} catch (SQLException e) {
			Logger.getLogger(Function_class.class.getName()).log(Level.SEVERE, null, e);
		
		}
		
		return total;
		
	}
	
//	public void setBorderJlabel (JLabel label, Color color) {
//		Border border = BorderFactory.createMatteBorder(0, 0, 1, 0, color);
//		label.setBorder(border);
//	}

}
