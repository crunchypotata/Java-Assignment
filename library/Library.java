import java.util.*;

public class Library {
    private final Map<Integer, Book> storage = new LinkedHashMap<>();
    private int nextId = 1;

    public Book addBook(String title, String author) {
        Book newBook = new Book(title, author, nextId++);
        storage.put(newBook.getId(), newBook);
        return newBook;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(storage.values());
    }

    public Book getBookById(int id) {
        return storage.get(id);
    }

    public boolean removeBook(int id) {
        return storage.remove(id) != null;
    }

    public boolean isEmpty() {
        return storage.isEmpty();
    }
}
