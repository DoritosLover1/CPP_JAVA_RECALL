package managementsystem;

public final class Magazine extends Book {

	public Magazine(String title, String author, int publicationYear, String isbn) {
		super(title, author, publicationYear, isbn);
	}

	@Override
	public void displayDetails() {
		System.out.println("Title: " + title + ", Author: " + author + ", Year: "
				+ publicationYear + ", ISBN: " + isbn);
	}

}
