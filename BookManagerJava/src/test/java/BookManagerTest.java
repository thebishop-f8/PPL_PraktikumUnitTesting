import com.praktikum.Book;
import com.praktikum.BookManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BookManagerTest {
    private BookManager bookManager;
    private Book sampleBook;

    @BeforeEach
    void setup() {
        bookManager = new BookManager();
        sampleBook = new Book("Judul Valid", "Penulis Valid", 2024);
    }

    @Test
    @DisplayName("1. PASSED: Menambahkan buku dan menghitung jumlah dengan benar")
    void testAddBookPassed() {
        bookManager.addBook(sampleBook);
        assertEquals(1, bookManager.getBookCount());
        assertTrue(bookManager.containsBook(sampleBook.getJudul_Buku()));
    }

    @Test
    @DisplayName("2. PASSED: Menghapus buku yang ada")
    void testRemoveExistingBookPassed() {
        bookManager.addBook(sampleBook);
        boolean removed = bookManager.removeBook(sampleBook.getJudul_Buku());
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    @Test
    @DisplayName("3. PASSED: Menghapus buku yang tidak ada")
    void testRemoveNonExistingBookPassed() {
        bookManager.addBook(sampleBook);
        int initialCount = bookManager.getBookCount();

        boolean removed = bookManager.removeBook("Buku Fiksi Non-existent");
        assertFalse(removed);
        assertEquals(initialCount, bookManager.getBookCount());
    }

    @Test
    @DisplayName("4. PASSED: Mencari buku berdasarkan author (case-insensitive)")
    void testFindBooksByAuthorPassed(){
        bookManager.addBook(new Book("Basis Data", "Erlangga", 2021));
        bookManager.addBook(new Book("Jaringan", "erLanGga", 2023));

        List<Book> erlanggaBooks = bookManager.findBooksByAuthor("Erlangga");
        assertEquals(2, erlanggaBooks.size());
    }

    @Test
    @DisplayName("5. PASSED: Menguji semua getter dan toString Book")
    void testBookGettersAndToStringPassed() {
        Book buku = new Book("Judul Uji", "Penulis Uji", 2005);
        assertEquals("Judul Uji", buku.getJudul_Buku());
        assertEquals("Penulis Uji", buku.getPenulis());
        assertEquals(2005, buku.getTahun());
        assertEquals("Judul Uji by Penulis Uji (2005)", buku.toString());
    }

    @Test
    @DisplayName("6. PASSED: Menguji validasi Exception Book (Judul kosong)")
    void testBookConstructorJudulKosongPassedExceptionTest() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("", "Penulis", 2020);
        });
    }

    @Test
    @DisplayName("7. PASSED: Menguji findBooksByYear")
    void testFindBooksByYearPassed() {
        bookManager.addBook(new Book("Book A", "X", 2010));
        bookManager.addBook(new Book("Book B", "Y", 2010));
        bookManager.addBook(new Book("Book C", "Z", 2015));

        List<Book> books2010 = bookManager.findBooksByYear(2010);
        assertEquals(2, books2010.size());
    }

    @Test
    @DisplayName("8. PASSED: Menguji equals dan hashCode")
    void testBookEqualsAndHashCodePassed() {
        Book book1 = new Book("Judul Sama", "Penulis Sama", 2022);
        Book book2 = new Book("Judul Sama", "Penulis Sama", 2022);

        assertTrue(book1.equals(book2));
        assertEquals(book1.hashCode(), book2.hashCode());

        Book book3 = new Book("Judul Beda", "Penulis Sama", 2022);
        assertFalse(book1.equals(book3));
    }

    @Test
    @DisplayName("9. FAILED: Add Book (Assertion Gagal karena hasil tidak sesuai harapan)")
    void testAddBookFailed() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook (buku);

        assertEquals(5, bookManager.getBookCount());
    }

    @Test
    @DisplayName("10. FAILED: Contains Book (Assertion Gagal karena hasil kebalikan dari harapan)")
    void testContainsBookFailed() {
        bookManager.addBook(sampleBook);

        assertFalse(bookManager.containsBook(sampleBook.getJudul_Buku()));
    }
}