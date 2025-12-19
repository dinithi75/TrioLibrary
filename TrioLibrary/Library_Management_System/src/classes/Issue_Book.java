package classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;

public class Issue_Book {
	
	private int book_id;
	private int member_id;
	private String status; //issued - returned - lost
	private String issueDate;
	private String returnDate;
	private String note;
	
	Book book = new Book ();
	Function_class func = new Function_class();
	
	public Issue_Book() {
	}
	
	public Issue_Book(int book_id, int member_id, String status, String issueDate, String returnDate, String note) {
		this.book_id = book_id;
		this.member_id = member_id;
		this.status = status;
		this.issueDate = issueDate;
		this.returnDate = returnDate;
		this.note = note;
	}

	public int getBook_id() {
		return book_id;
	}

	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}

	public int getMember_id() {
		return member_id;
	}

	public void setMember_id(int member_id) {
		this.member_id = member_id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}
	
	//add a new issue
	public void addIssue (int book_id, int member_id, String status, String issueDate, String returnDate, String note) {
		String insertQuery = "INSERT INTO `issue_book`(`book_id`, `member_id`, `status`, `issueDate`, `returnDate`, `note`) VALUES (?,?,?,?,?,?)";
		
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(insertQuery);
			ps.setInt(1, book_id);
			ps.setInt(2, member_id);
			ps.setString(3, status);
			ps.setString(4, issueDate);
			ps.setString(5, returnDate);
			ps.setString(6, note);
			
			if (ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null, "Book is issued");
			}
			
			else {
				JOptionPane.showMessageDialog(null, "Book cannot be issued");
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, e);
		
		}
	}
	
	//check if this book is available
	public boolean checkBookAvailability(int book_id) {
		//get the book quantity from table books and compare it to the number of book issued in the table issue_book
		boolean availability = false;
		
		try {
			//get the book quantity
			Book selectedBook = book.getBookById (book_id);
			int quantity = selectedBook.getQuantity();
			
			//get the number of books issued (the same book)
			int issued_book_count = countData (book_id);
			
			if (quantity >= issued_book_count){
				availability = true;
			}
			
			else {
				availability = false;
			}
		  
	 	} catch (SQLException e) {
			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, e);
		
		} 
		
		return availability;
	}
	
	//function to count the number of books issued
	public int countData (int book_id) {
		int total = 0;
		ResultSet rs;
		PreparedStatement ps;
		
		try {
			ps = DB.getConnection().prepareStatement("SELECT COUNT(*) as total FROM `issue_book` WHERE `book_id`= ? AND `status` = 'issued';");
			ps.setInt(1, book_id);
			
			rs = ps.executeQuery();
			
			if (rs.next()) {
				total = rs.getInt("total");
			}
		
		} catch (SQLException e) {
			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, e);
		
		}
		
		return total;

	}
	
	//function to populate an arrayList with issued/returned/lost books
	public ArrayList <Issue_Book> issuedBookList (String status){
		//create a list
		ArrayList <Issue_Book> issuedBookList = new ArrayList <>();
		String query;
		
		if (status.equals("")) {//if the status is empty > show all data
			query = "SELECT * FROM issue_book";
		}
		
		else {//show data depending on the selected status
			query = "SELECT * FROM issue_book WHERE status = '" + status + "';";
		}
		
		try {
			
			ResultSet rs = func.getData (query);
			
			Issue_Book issBook;
			
			while (rs.next()) {
				issBook = new Issue_Book (rs.getInt(1), rs.getInt(2), rs.getString(3), 
										  rs.getString(4), rs.getString(5), rs.getString(6));
				issuedBookList.add(issBook);
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, e);
		
		}
		
		return issuedBookList;
	}

	//update a issue 
	public void updateIssue (int book_id, int member_id, String status, String issueDate, String returnDate, String note) {
		String updateQuery = "UPDATE `issue_book` SET `status`= ?,`returnDate`= ?,`note`= ? WHERE `book_id`= ? AND `member_id`= ? AND `issueDate`= ?";
		
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(updateQuery);
			ps.setString(1, status);
			ps.setString(2, returnDate);
			ps.setString(3, note);
			
			ps.setInt(4, book_id);
			ps.setInt(5, member_id);
			ps.setString(6, issueDate);
			
			if (ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null, "Status updated");
			}
			
			else {
				JOptionPane.showMessageDialog(null, "Status cannot be updated");
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, e);
		
		}
	}

	//remove issue book record book_id, member_id, issueDate
	public void removeIssue (int book_id, int member_id, String issueDate) {
		String deleteQuery = "DELETE FROM `issue_book` WHERE `book_id`= ? AND `member_id`= ? AND `issueDate`= ?";
		
		try {
			PreparedStatement ps = DB.getConnection().prepareStatement(deleteQuery);
			
			ps.setInt(1, book_id);
			ps.setInt(2, member_id);
			ps.setString(3, issueDate);
			
			if (ps.executeUpdate() != 0) {
				JOptionPane.showMessageDialog(null, "Issue deleted");
			}
			
			else {
				JOptionPane.showMessageDialog(null, "Issue cannot be deleted");
			}
			
		} catch (SQLException e) {
			Logger.getLogger(Issue_Book.class.getName()).log(Level.SEVERE, null, e);
		
		}
	}
}
