class Book {
    String isbn;
    String title;
    String author;
    static int totalBooks = 0;

    static {
        System.out.println("Library Book Management System is Ready");
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }
}

public class Q8_LibraryManagementSystem {
    public static void main(String[] args) {
        Book b1 = new Book("ISBN101", "Java Basics", "James");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido");
        Book b3 = new Book("ISBN103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        Book.displayTotalBooks();
    }
}
