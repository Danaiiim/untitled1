import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {

    private ArrayList<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;

        while (running) {
            System.out.println("\nWelcome to Library App!");
            System.out.println("1. Print all books");
            System.out.println("2. Add new book");
            System.out.println("3. Search books by title");
            System.out.println("4. Borrow a book");
            System.out.println("5. Return a book");
            System.out.println("6. Delete a book by id");
            System.out.println("7. Quit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // съедает Enter

            switch (choice) {
                case 1:
                    printAllBooks();
                    break;
                case 2:
                    addNewBook();
                    break;
                case 3:
                    searchBooksByTitle();
                    break;
                case 4:
                    borrowBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    deleteBookById();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public void printAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public void addNewBook() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        Book book = new Book(title, author, year);
        books.add(book);

        System.out.println("Book added: " + book);
    }

    public void searchBooksByTitle() {
        System.out.print("Enter part of title: ");
        String search = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(search)) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found with this title");
        }
    }

    public void borrowBook() {
        System.out.print("Enter book id to borrow: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean found = false;

        for (Book book : books) {
            if (book.getId() == id) {
                found = true;

                if (book.isAvailable()) {
                    book.markAsBorrowed();
                    System.out.println("Book borrowed: " + book);
                } else {
                    System.out.println("Book is already borrowed");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }
    }

    public void returnBook() {
        System.out.print("Enter book id to return: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean found = false;

        for (Book book : books) {
            if (book.getId() == id) {
                found = true;

                if (!book.isAvailable()) {
                    book.markAsReturned();
                    System.out.println("Book returned: " + book);
                } else {
                    System.out.println("Book was not borrowed");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }
    }

    public void deleteBookById() {
        System.out.print("Enter book id to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean removed = books.removeIf(book -> book.getId() == id);

        if (removed) {
            System.out.println("Book deleted");
        } else {
            System.out.println("Book not found");
        }
    }

    public static void main(String[] args) {
        LibraryApp app = new LibraryApp();
        app.run();
    }
}





