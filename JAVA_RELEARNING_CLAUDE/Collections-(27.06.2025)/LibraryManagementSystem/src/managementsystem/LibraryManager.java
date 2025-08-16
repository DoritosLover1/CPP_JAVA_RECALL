package managementsystem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LibraryManager {
	private List<Book> books;
	private int bookCount;
	
	public LibraryManager(int capacity) {
		books = new ArrayList<>(capacity);
		bookCount = 0;
	}

	public boolean addBook(Book book) {	
		if (book == null) {
			System.out.println("Cannot add null book.");
			return false;
		}else {
			for(Book book_inside: books) {
				if (book_inside.isbn.equals(book.isbn)) {
					System.out.println("Book with ISBN " + book.isbn + " already exists.");
					return false;
				}
			}
			if (bookCount < books.size()) {
				books.add(book);
				bookCount++;
				return true;
			} else {
				System.out.println("Library is full. Cannot add more books.");
			}
		}
		return false;
	}

	public List<Book> getBooksByYearRange(int startYear, int endYear) {
		List<Book> filteredBooks = new ArrayList<>();
		for (Book book : books) {
			if (book.publicationYear >= startYear && book.publicationYear <= endYear) {
				filteredBooks.add(book);
			}
		}
		return filteredBooks;
	}
		
	public Book findBookByISBN(String isbn) {
		for (Book book : books) {
			if (book.isbn.equals(isbn)) {
				return book;
			}
		}
		System.out.println("Book with ISBN " + isbn + " not found.");
		return null;
	}
	
	public List<Book> getBooksByAuthor(String author) {
		List<Book> filteredBooks = new ArrayList<>();
		for (Book book : books) {
			if (book.author.equalsIgnoreCase(author)) {
				filteredBooks.add(book);
			}
		}
		return filteredBooks;
	}
	
	public void printAllBooks() {
		if (bookCount == 0) {
			System.out.println("No books in the library.");
			return;
		}else {
			Iterator<Book> iterator = books.iterator();
			while(iterator.hasNext()) {
				Book book = iterator.next();
				System.out.println("----------------------------");
				book.displayDetails();
				System.out.println("----------------------------");
			}
		}
	}

	// Kitap ödünç alma ve iade etme ayrıca mevcut kitapları yazdırma var.
}
