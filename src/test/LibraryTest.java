
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    private Library library;
    private Book book1, book2, duplicate;

    @BeforeEach
    void setup() {
        library = new Library();
        book1 = new Book("Clean Code", "Robert C. Martin");
        book2 = new Book("Effective Java", "Joshua Bloch");
        duplicate = new Book("clean code", "robert c. martin"); // тот же, но в другом регистре
    }

    @Test
    void addBook_increasesCount() {
        library.addBook(book1);
        assertEquals(1, library.getBookCount());
        assertEquals(List.of(book1), library.getBooks());
    }

    @Test
    void addBook_null_isIgnored() {
        library.addBook(null);
        assertEquals(0, library.getBookCount());
    }

    @Test
    void addBook_duplicate_isNotAdded() {
        library.addBook(book1);
        library.addBook(duplicate);
        assertEquals(1, library.getBookCount(), "Duplicate book should not be added");
    }

    @Test
    void removeBook_existing_returnsTrue_andDecreasesCount() {
        library.addBook(book1);
        boolean removed = library.removeBook(book1);
        assertTrue(removed);
        assertEquals(0, library.getBookCount());
    }

    @Test
    void removeBook_nonExisting_returnsFalse() {
        assertFalse(library.removeBook(book2));
        assertEquals(0, library.getBookCount());
    }

    @Test
    void removeBook_null_returnsFalse() {
        library.addBook(book1);
        assertFalse(library.removeBook(null));
        assertEquals(1, library.getBookCount());
    }

    @Test
    void getBooks_isUnmodifiable() {
        library.addBook(book1);
        List<Book> view = library.getBooks();
        assertThrows(UnsupportedOperationException.class, () -> view.add(book2));
    }

    @Test
    void book_equals_hashCode_contract() {
        assertEquals(book1, duplicate);
        assertEquals(book1.hashCode(), duplicate.hashCode());
    }
}