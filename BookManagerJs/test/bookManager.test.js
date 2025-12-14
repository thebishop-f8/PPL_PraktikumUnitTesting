const Book = require('../Book');
const BookManager = require('../BookManager');

describe('BookManager', () => {
    let bookManager;
    let book1;
    let book2;
    let book3;

    beforeEach(() => {
        bookManager = new BookManager();

        book1 = new Book("Pemrograman Dasar", "Budi", 2020);
        book2 = new Book("Basis Data", "Triangga", 2021);
        book3 = new Book("Algoritma Lanjut", "Budi", 2022);
        
        bookManager.addBook(book1);
        bookManager.addBook(book2);
        bookManager.addBook(book3);
    });

    test('Test menambahkan buku (FAILED intentional)', () => {
        const initialCount = bookManager.getBookCount();
        const newBook = new Book("Test Book", "Test Author", 2023);
        bookManager.addBook(newBook);
        expect(bookManager.getBookCount()).toBe(10); 
    });
    
    test('should throw error when adding null book', () => {
        expect(() => bookManager.addBook(null)).toThrow("Book cannot be null or empty");
    });
    
    test('should throw error when removing with null or empty title', () => {
        expect(() => bookManager.removeBook(null)).toThrow("Title cannot be null or empty");
        expect(() => bookManager.removeBook("")).toThrow("Title cannot be null or empty");
        expect(() => bookManager.removeBook("  ")).toThrow("Title cannot be null or empty");
    });
    
    test('Test menghapus buku yang ada (FAILED intentional)', () => {
        const removed = bookManager.removeBook("Basis Data");
        expect(removed).toBe(false); 
        expect(bookManager.getBookCount()).toBe(2);
    });
    
    test('Test menghapus buku yang tidak ada', () => {
        const removed = bookManager.removeBook("Buku Nonexistent");
        expect(removed).toBe(false);
        expect(bookManager.getBookCount()).toBe(3); 
    });

    test('should throw error when finding by null or empty author', () => {
        expect(() => bookManager.findBooksByAuthor(null)).toThrow("Author cannot be null or empty");
        expect(() => bookManager.findBooksByAuthor("")).toThrow("Author cannot be null or empty");
    });

    test('Test mencari buku berdasarkan author', () => {
        const budiBooks = bookManager.findBooksByAuthor("Budi"); 
        expect(budiBooks.length).toBe(2);
        
        const budiBooksLower = bookManager.findBooksByAuthor("bUdI"); 
        expect(budiBooksLower.length).toBe(2);
    });
    
    test('should throw error when finding by invalid year', () => {
        expect(() => bookManager.findBooksByPartialYear(-1)).toThrow("Year must be between 0 and 2100");
        expect(() => bookManager.findBooksByPartialYear(3000)).toThrow("Year must be between 0 and 2100");
    });

    test('should find books by publication year', () => {
        const books2021 = bookManager.findBooksByPartialYear(2021);
        expect(books2021.length).toBe(1);
        expect(books2021).toContainEqual(book2);
    });
    
    test('should correctly check if title exists and clear all books', () => {
        expect(bookManager.contains("Basis Data")).toBe(true);
        expect(bookManager.contains("Buku Baru")).toBe(false);
        expect(() => bookManager.contains(null)).toThrow("Title cannot be null or empty");

        const cleared = bookManager.clearAllBook();
        expect(cleared).toBe(true);
        expect(bookManager.getBookCount()).toBe(0);
    });

    test('Test mendapatkan semua buku', () => {
        const allBooks = bookManager.getAllBooks();
        expect(allBooks.length).toBe(3);
    });
});

describe('Book', () => {
    test('should throw error for null or invalid input in Book constructor', () => {
        expect(() => new Book(null, "Author", 2000)).toThrow("Title cannot be null or empty");
        expect(() => new Book("Title", " ", 2000)).toThrow("Author cannot be null or empty");
        expect(() => new Book("Title", "Author", -5)).toThrow("Year must be between 0 and 2100");
    });
    
    test('should correctly implement toString and equals methods (FAILED intentional)', () => {
        const bookA = new Book("Sistem Operasi", "X", 2010);
        const bookB = new Book("Sistem Operasi", "X", 2010);
        const bookC = new Book("Basis Data", "Y", 2011);

        expect(bookA.toString()).toBe("Sistem Operasi oleh X (2010)"); 
        
        expect(bookA.equals(bookB)).toBe(true);
        expect(bookA.equals(bookC)).toBe(false);
        expect(bookA.equals({ title: "Sistem Operasi" })).toBe(false); 
    });
});