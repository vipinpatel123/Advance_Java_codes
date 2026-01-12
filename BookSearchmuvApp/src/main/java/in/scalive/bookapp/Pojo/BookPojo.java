package in.scalive.bookapp.Pojo;

public class BookPojo {
	   private int bookId;
	   private String bookName;
	   private String subject;
	   private double price;
	public BookPojo(int bookId, String bookName, String subject, double price) {
		super();
		this.bookId = bookId;
		this.bookName = bookName;
		this.subject = subject;
		this.price = price;
	}
	public BookPojo() {
		
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "BookPojo [bookId=" + bookId + ", bookName=" + bookName + ", subject=" + subject + ", price=" + price + "]";
	}
	   
	}

