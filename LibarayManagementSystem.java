package SYNTECXHUB;

import java.util.ArrayList;
import java.util.Scanner;

class Book{
	private String  title;
	private String author;
	private boolean  isavailable;
	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", isavailable=" + isavailable + "]";
	}
	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}
	/**
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**
	 * @return the author
	 */
	public String getAuthor() {
		return author;
	}
	/**
	 * @param author the author to set
	 */
	public void setAuthor(String author) {
		this.author = author;
	}
	/**
	 * @return the isavailable
	 */
	public boolean isIsavailable() {
		return isavailable;
	}
	/**
	 * @param isavailable the isavailable to set
	 */
	public void setIsavailable(boolean isavailable) {
		this.isavailable = isavailable;
	}
	public Book(String title, String author, boolean isavailable) {
		super();
		this.title = title;
		this.author = author;
		this.isavailable = isavailable;
	}
	public void setAvailable(boolean b) {
		// TODO Auto-generated method stub
		
	}
	
}
class Library{
	private ArrayList<Book> books=new ArrayList<>();
	public void addBook(String title,String author) {
		Book newBook=new Book(title,author,true);
		books.add(newBook);
		System.out.println("Book Added Successfully");
	}
	public void displayBook() {
		if(books.isEmpty()) {
			System.out.println("no Book Av ailable in the  Library");
		}
		else {
			System.out.println("Available in the libarary:");
			for(Book book:books) {
				System.out.println(book);
			}
			
		}
	}
	public void borrowbook(String title) {
		for(Book book:books) {
			if(book.getTitle().equalsIgnoreCase(title)) {
				if(book.isIsavailable()) {
					book.setAvailable(false);
					System.out.println("YOU HAVA SUCCESSFULLY BORROWD"+title);
				}else {
					System.out.print("sorry,the book is currently borrowed");
				}
				return;
			}
			
		}
		System.out.print("book not found in the library");
	}
	public void returnBook(String title) {
		for(Book book:books) {
			if(book.getTitle().equalsIgnoreCase(title)) {
				if(!book.isIsavailable()) {
					book.setAvailable(true);
					System.out.println("you have successfull returned"+title);
				}else {
					System.out.println("you have wasn't returned"+title);

					
				}
				return;
			}
		}
		System.out.println("book not found in the library:");
	}
}

public class LibarayManagementSystem {
	private static Scanner sc=new Scanner(System.in);
	public static void main(String args[]) {
		Library library= new Library();
		boolean exit=false;
		while(!exit) {
			System.out.println("\n==== library Management Systeem======");
			System.out.println("1.add a new book");
			System.out.println("2.Dispaly All book");
			System.out.println("3. borrow a book");
			System.out.println("4.return a book");
			System.out.println("5.exit");
			System.out.println("ENTER YOUR CHOICE");
			int choice =sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:
				 addBookToLibrary(library);
				 break;
			case 2:
				borrowBookFromLirary(library);
				 break;	 
			case 3:
				 returnBookTOLibrary(library);
				 break;	 
			
			case 4:
				DisplayTOLibrary(library);
				 break;	 
			case 5:
				exit=true;
				System.out.println("Existing the library managment system");
				break;
			default:
					System.out.println("invalid choice,,,,,,");
			}
		}
		
	}
	private static void  addBookToLibrary(Library library) {
		System.out.println("Enter the Title of the Book");
		String title=sc.nextLine();
		System.out.println("Enter the author of the book:");
		String author= sc.nextLine();
		library.addBook(title,author);
	}
	private static void borrowBookFromLirary(Library library) {
		System.out.println("Enter the Title of the book to borrow:");
		String title =sc.nextLine();
		library.borrowbook(title);
		
	}
	private static void returnBookTOLibrary(Library library) {
		System.out.println("Enter the Title of the book to return:");
		String title =sc.nextLine();
		library.returnBook(title);
		
	}
	private static void DisplayTOLibrary(Library library) {
		System.out.println("Enter the Title of the book to return:");
		String title =sc.nextLine();
		library.returnBook(title);
		
	}
	

}
