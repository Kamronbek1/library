import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

class Book {
    private int id;
    private String title;
    private String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: '" + title + "', Author: '" + author + "'";
    }
}

class Library {
    private List<Book> books;
    private int nextId;

    public Library() {
        books = new ArrayList<>();
        nextId = 1;
    }

    // Метод для добавления книги
    public void addBook(String title, String author) {
        Book newBook = new Book(nextId++, title, author);
        books.add(newBook);
        System.out.println("Book added successfully.");
    }

    public void getAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("All books in the library:");
        books.forEach(System.out::println);
    }

    public void getBookById(int id) {
        Optional<Book> book = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst();

        if (book.isPresent()) {
            System.out.println("Book found: " + book.get());
        } else {
            System.out.println("No book found with ID: " + id);
        }
    }

    public void removeBook(int id) {
        boolean removed = books.removeIf(book -> book.getId() == id);
        if (removed) {
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("No book found with ID: " + id);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Library library = new Library();

            while (true) {
                System.out.println("\n=== Library Menu ===");
                System.out.println("1. Add a book");
                System.out.println("2. View all books");
                System.out.println("3. View book by ID");
                System.out.println("4. Remove book by ID");
                System.out.println("5. Exit");
                System.out.println("====================");
                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter the title of the book: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter the author of the book: ");
                        String author = scanner.nextLine();
                        library.addBook(title, author);
                        break;

                    case 2:
                        library.getAllBooks();
                        break;

                    case 3:
                        System.out.print("Enter book ID: ");
                        int bookId = scanner.nextInt();
                        library.getBookById(bookId);
                        break;

                    case 4:
                        System.out.print("Enter book ID to remove: ");
                        int removeId = scanner.nextInt();
                        library.removeBook(removeId);
                        break;

                    case 5:
                        System.out.println("Exiting from the library.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice, please try again.");
                }
            }
        }
    }
}
