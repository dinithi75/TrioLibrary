package classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;
import java.sql.Date;

public class Book {

	private int id;
	private String ISBN;
	private String Name;
	private String Author;
	private String Genre;
	private Integer Quantity;
	private String Publisher;
	private double Price;
	private  String Date_Recieved;
	private String Book_Description;

	Function_class func = new Function_class();
	
	
	public Book() {
	}


	public Book(int ID, String ISBN, String name, String author, String genre, Integer quantity, String publisher,
			double price, String date_Recieved, String book_Description) {
		this.id = ID;
		this.ISBN = ISBN;
		this.Name = name;
		this.Author = author;
		this.Genre = genre;
		this.Quantity = quantity;
		this.Publisher = publisher;
		this.Price = price;
		this.Date_Recieved = date_Recieved;
		this.Book_Description = book_Description;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getISBN() {
		return ISBN;
	}


	public void setISBN(String iSBN) {
		this.ISBN = ISBN;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		this.Name = name;
	}


	public String getAuthor() {
		return Author;
	}


	public void setAuthor(String author) {
		this.Author = author;
	}


	public String getGenre() {
		return Genre;
	}


	public void setGenre(String genre) {
		this.Genre = genre;
	}


	public Integer getQuantity() {
		return Quantity;
	}


	public void setQuantity(Integer quantity) {
		this.Quantity = quantity;
	}


	public String getPublisher() {
		return Publisher;
	}


	public void setPublisher(String publisher) {
		this.Publisher = publisher;
	}


	public double getPrice() {
		return Price;
	}


	public void setPrice(double price) {
		this.Price = price;
	}


	public String getDate_Recieved() {
		return Date_Recieved;
	}


	public void setDate_Recieved(String date_Recieved) {
		this.Date_Recieved = date_Recieved;
	}


	public String getBook_Description() {
		return Book_Description;
	}


	public void setBook_Description(String book_Description) {
		this.Book_Description = book_Description;
	}
	
		//Insert a new book function
	public void addBook(String ISBN, String name, String author, String genre, Integer quantity, String publisher,
			double price, String date_Recieved, String book_Description) {
		
		String insertQuery = "INSERT INTO `books`(`ISBN`, `Name`, `Author`, `Genre`, `Quantity`, `Publisher`, `Price`, `Date_Recieved`, `Book_Description`) VALUES (?,?,?,?,?,?,?,?,?)";
	
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(insertQuery);
			
			ps.setString(1,ISBN);
			ps.setString(2, name);
			ps.setString(3, author);
			ps.setString(4, genre);
			ps.setInt(5,quantity);
			ps.setString(6, publisher);
			ps.setDouble(7,price);
			ps.setString(8,date_Recieved);
			ps.setString(9, book_Description );
			
			if(ps.executeUpdate() != 0)
			{
				JOptionPane.showMessageDialog(null, "Book Added","Add Book",1);
			}
			else
			{
				JOptionPane.showMessageDialog(null, "Book not added","Add book",2);
			}
			
		}catch(SQLException e) {
			Logger.getLogger(Book.class.getName()).log(Level.SEVERE,null,e);
		}
	}
		// edit a selected book function
		//Insert a new book function
		public void editBook(String ISBN, String name, String author, String genre, Integer quantity, String publisher,
				double price, String date_Recieved, String book_Description) {
			
			String updateQuery = "UPDATE `books` SET `Name`=?,`Author`=?,`Genre`=?,`Quantity`=?,`Publisher`=?,`Price`=?,`Date_Recieved`=?,`Book_Description`=? WHERE `ISBN`=?";
		
			try {
				PreparedStatement ps = DB.getConnection().prepareStatement(updateQuery);
				
				//ps.setString(1,ISBN);
				ps.setString(1, name);
				ps.setString(2, author);
				ps.setString(3, genre);
				ps.setInt(4,quantity);
				ps.setString(5, publisher);
				ps.setDouble(6,price);
				ps.setString(7,date_Recieved);
				ps.setString(8, book_Description );
				ps.setString(9, ISBN);
				
				if(ps.executeUpdate() != 0)
				{
					JOptionPane.showMessageDialog(null, "Book Edited","Edit Book",1);
				}
				else
				{
					JOptionPane.showMessageDialog(null, "Book not edited","Edit book",2);
				}
				
			}catch(SQLException e) {
				Logger.getLogger(Book.class.getName()).log(Level.SEVERE,null,e);
			}
				}
		
		
		
	
	public Book getBookByISBN(String ISBN) throws SQLException
	{
		
		String query = "SELECT * FROM `books` WHERE `ISBN` = '" + ISBN + "';";
		ResultSet rs = func.getData(query);
		
		if(rs.next())
		{
			
			return new Book(rs.getInt(1), rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getInt(6),rs.getString(7),rs.getDouble(8),rs.getString(9),rs.getString(10));
		}
		else 
		{
			return null;
		}

}
	//remove book by ISBN
		public void removeBook(String ISBN) 
		{
			String removeQuery = "DELETE FROM `books` WHERE `ISBN` = ?";
			try {
				PreparedStatement ps = DB.getConnection().prepareStatement(removeQuery);
				
				ps.setString(1, ISBN);
				
				if(ps.executeUpdate() != 0) {
					JOptionPane.showMessageDialog(null,"Book Deleted", "remove",1);
				}
				
				else {
					JOptionPane.showMessageDialog(null,"Book not Deleted", "remove",2);
				}
				}catch (SQLException ex) {
					Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null,ex);
				}
				
			}	
		public ArrayList<Book>BookList(String query)
		{
			ArrayList<Book> bList = new ArrayList<>();
			
			try {
				
				if (query.equals(""))//if the user enter empty string make this the default select
				{
					query = "SELECT * FROM `books`";
				}
				
				ResultSet rs = func.getData(query);
				
				Book book;
				
				while(rs.next()) 
				{
					book = new Book(rs.getInt("id"),rs.getString("ISBN"),rs.getString("Name"),rs.getString("Author"),rs.getString("Genre"),rs.getInt("Quantity"),rs.getString("Publisher"),rs.getDouble("Price"), rs.getString("Date_Recieved"), rs.getString("Book_Description"));
					bList.add(book);
				}
			}catch (SQLException ex) {
				Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
			}
			return bList;
			
		}
	

	//get book by id

	public Book getBookById (Integer id) throws SQLException {
		String query = "SELECT * FROM books WHERE id = " + id;
		
		ResultSet rs = func.getData (query);
		
		if (rs.next()) {
			return new Book (rs.getInt(1), rs.getString(2),rs.getString(3),rs.getString(4),
					rs.getString(5),rs.getInt(6),rs.getString(7),rs.getDouble(8),rs.getString(9),rs.getString(10));
		}
		
		else {
			return null;
		}
	}
	
	public void setQuantity_update(int book_id, int quantity) {
		String updateQtyQuery;
		PreparedStatement ps;
		
		try {
			
			
			updateQtyQuery = "UPDATE books SET Quantity = ? WHERE id = ?";
				
			ps = DB.getConnection().prepareStatement(updateQtyQuery);
			
			ps.setInt(1, quantity);
			ps.setInt(2, book_id);
			
			if (ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null, "Book quantity is updated");
			} 
			
			else {
				JOptionPane.showMessageDialog(null, "Book quantity cannot be updated");
			}
			
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(null, "Select the specific issue record");
			
		}
	}
	

}
