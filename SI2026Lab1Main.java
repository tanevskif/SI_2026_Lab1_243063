import java.util.ArrayList;

class Book {
    String title;
    String author;
    String genre;
    boolean borrowed;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.borrowed = false;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public boolean searchBook(String title) {
    for (Book book : books) {
        if (book.title.equalsIgnoreCase(title)) {
            return true;
        }
    }
    return false;
}

    public void borrowBook(String title) {

    }

    public void returnBook(String title) {

    }

    public void printBooksByGenre(String genre) {

    }

    public int countAvailableBooks() {
        return 0;
    }

    public void printBorrowedBooks() {

    }
}

public class SI2026Lab1Main {

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new Book("The Hobbit", "Tolkien", "Fantasy"));
        library.addBook(new Book("1984", "Orwell", "Dystopia"));
        library.addBook(new Book("Clean Code", "Robert Martin", "Programming"));

        System.out.println("Library system initialized.");
        System.out.println("Search for The Hobbit: " + library.searchBook("The Hobbit"));
    }
}
