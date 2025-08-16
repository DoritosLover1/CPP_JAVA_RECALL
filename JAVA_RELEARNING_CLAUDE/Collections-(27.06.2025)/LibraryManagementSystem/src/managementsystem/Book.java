package managementsystem;

public abstract sealed class Book permits FictionBook, NonFictionBook, Textbook, Magazine{
	protected String title = "";
	protected String author = "";
	protected int publicationYear = 0;
	protected String isbn = "";

	public Book(String title, String author, int publicationYear, String isbn) {
		this.title = title;
		this.author = author;
		this.publicationYear = publicationYear;
		this.isbn = isbn;
	}

	public abstract void displayDetails();

}
