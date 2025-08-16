package managementsystem;

public final class NonFictionBook extends Book {

	public NonFictionBook(String title, String author, int publicationYear, String isbn) {
		super(title, author, publicationYear, isbn);
	}

	@Override
	public void displayDetails() {
		System.out.println("Title: " + title + ", Author: " + author + ", Year: "
				+ publicationYear + ", ISBN: " + isbn);
	}

}
