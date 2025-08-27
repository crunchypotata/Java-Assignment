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
            System.out.println("\n==== Меню ====");
            System.out.println("\n1. Добавить книгу");
            System.out.println("2. Посмотреть все книги");
            System.out.println("3. Найти книгу по Id");
            System.out.println("4. Удалить книгу");
            System.out.println("5. Выход");
            System.out.print("\nВведите номер выбранного действия: ");

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            switch (line) {
                case "1" -> addBookFlow();
                case "2" -> listBooksFlow();
                case "3" -> getByIdFlow();
                case "4" -> removeFlow();
                case "5" -> {
                    System.out.println("Выход из программы...");
                    return;
                }
                default -> System.out.println("Некорректное значение.Выберите число от 1 до 5");
            }
        }
    }

    private void addBookFlow() {
        System.out.print("Введите название книги: ");
        String title = scanner.nextLine().trim();
        System.out.print("Введите автора книги: ");
        String author = scanner.nextLine().trim();

        Book newBook = library.addBook(title, author);
        System.out.println("Книга добавлена. " + newBook);
    }
    private void listBooksFlow() {
        if (library.isEmpty()) {
            System.out.println("В библиотеке нет книг.");
            return;
        }
        List<Book> books = library.getAllBooks();
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private void getByIdFlow() {
        Integer id = readInt("Введите Id книги: ");
        if (id == null) return;
        Book b = library.getBookById(id);
        if (b == null) System.out.println("Книга с таким Id не найдена.");
        else System.out.println("Найдена: " + b);
    }

    private void removeFlow() {
        Integer id = readInt("Введите Id книги для удаления: ");
        if (id == null) return;
        boolean removed = library.removeBook(id);
        if (removed) {
            System.out.println("Книга удалена.");
        } else {
            System.out.println("Книга с таким Id не найдена.");
        }
    }

    private Integer readInt(String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода: нужно число.");
            return null;
        }
    }
}
