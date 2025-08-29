import java.util.List;
import java.util.Scanner;

public class LibraryMenu {
    private Library library;
    private final Scanner scanner = new Scanner(System.in);

    public LibraryMenu(Library library) {
        this.library = library;
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n==== Menu ====");
            System.out.println("\n1. Add book");
            System.out.println("2. View all books");
            System.out.println("3. Find book by Id");
            System.out.println("4. Delete book");
            System.out.println("5. Exit");
            System.out.print("\nYou choice: ");

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            switch (line) {
                case "1" -> addBookFlow();
                case "2" -> listBooksFlow();
                case "3" -> getByIdFlow();
                case "4" -> removeFlow();
                case "5" -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid value. Please select a number from 1 to 5");
            }
        }
    }

    private void addBookFlow() {
        System.out.print("Name of book: ");
        String title = scanner.nextLine().trim();
        System.out.print("Autor the book: ");
        String author = scanner.nextLine().trim();

        Book newBook = library.addBook(title, author);
        System.out.println("Book added. " + newBook);
    }
    private void listBooksFlow() {
        if (library.isEmpty()) {
            System.out.println("There is any book.");
            return;
        }
        List<Book> books = library.getAllBooks();
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private void getByIdFlow() {
        Integer id = readInt("Book Id: ");
        if (id == null) return;
        Book newBook1 = library.getBookById(id);
        if (newBook1 == null) System.out.println("Book not found.");
        else System.out.println("Found: " + newBook1);
    }

    private void removeFlow() {
        Integer id = readInt("Ender Id for deleting: ");
        if (id == null) return;
        boolean removed = library.removeBook(id);
        if (removed) {
            System.out.println("The book removed.");
        } else {
            System.out.println("Book with this Id not found.");
        }
    }

    private Integer readInt(String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.out.println("Input error: need a number.");
            return null;
        }
    }
}
