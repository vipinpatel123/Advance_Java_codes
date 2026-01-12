package in.scalive.bookapp.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.scalive.bookapp.Pojo.BookPojo;
import in.scalive.bookapp.dbutil.DBConnection;

public class BookDao {
	public static List<BookPojo> getBooksBySubject(String subject) throws SQLException{
		Connection conn=DBConnection.getConnection();
		PreparedStatement ps=conn.prepareStatement("Select * from allbooks where subject=?");
		ps.setString(1, subject);
		ResultSet rs=ps.executeQuery();
		List<BookPojo> bookList=new ArrayList<>();
		while(rs.next()) {
			BookPojo book=new BookPojo();
			book.setBookId(rs.getInt("bookid"));
			book.setBookName(rs.getString("bookname"));
			book.setSubject(rs.getString("subject"));
			book.setPrice(rs.getDouble("price"));
			bookList.add(book);			
		}
		return bookList;
	}

}
