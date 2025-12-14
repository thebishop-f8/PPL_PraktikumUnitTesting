import unittest
from book import Book
from bookmanager import BookManager

class TestBookManager(unittest.TestCase):
    def setUp(self):
        self.bookmanager = BookManager()
        self.book1 = Book("Pemrograman Dasar", "Handi", 2020)
        self.book2 = Book("Basis Data Lanjut", "Perlance", 2021)
        self.book3 = Book("Algoritma Modern", "Handi", 2020)
        
        self.bookmanager.add_book(self.book1)
        self.bookmanager.add_book(self.book2)

    def test_add_book_FAILED(self):
        book_new = Book("Struktur Data", "Budi", 2023)
        self.bookmanager.add_book(book_new)
        self.assertEqual(5, self.bookmanager.get_book_count())

    def test_remove_existing_book_FAILED(self):
        removed = self.bookmanager.remove_book("Pemrograman Dasar")
        self.assertFalse(removed)
        self.assertEqual(1, self.bookmanager.get_book_count())
    
    def test_remove_non_existing_book_PASSED(self):
        removed = self.bookmanager.remove_book("Buku Non-existent")
        self.assertFalse(removed)
        self.assertEqual(2, self.bookmanager.get_book_count())

    def test_find_books_by_author_PASSED(self):
        self.bookmanager.add_book(self.book3)

        found_books = self.bookmanager.find_books_by_author("Handi")
        self.assertEqual(2, len(found_books))
        self.assertIn(self.book1, found_books)
        self.assertIn(self.book3, found_books)
        self.assertNotIn(self.book2, found_books)

    def test_find_books_by_year_PASSED(self):
        self.bookmanager.add_book(self.book3)

        found_books = self.bookmanager.find_books_by_year(2020)
        self.assertEqual(2, len(found_books))
        self.assertIn(self.book1, found_books)
        self.assertIn(self.book3, found_books)
        self.assertNotIn(self.book2, found_books)

    def test_get_all_books_PASSED(self):
        all_books = self.bookmanager.get_all_books()
        self.assertEqual(2, len(all_books))
        self.assertIn(self.book1, all_books)
        self.assertIn(self.book2, all_books)
        
        all_books.pop() 
        self.assertEqual(2, self.bookmanager.get_book_count())

    def test_contains_PASSED(self):
        self.assertTrue(self.bookmanager.contains("Pemrograman Dasar"))
        self.assertFalse(self.bookmanager.contains("Struktur Data"))
        self.assertTrue(self.bookmanager.contains("basis data lanjut"))

    def test_clear_all_books_PASSED(self):
        self.bookmanager.clear_all_books()
        self.assertEqual(0, self.bookmanager.get_book_count())
        
    def test_add_book_with_none_PASSED_ExceptionTest(self):
        with self.assertRaises(ValueError):
            self.bookmanager.add_book(None)
            
    def test_find_books_by_year_invalid_PASSED_ExceptionTest(self):
        with self.assertRaises(ValueError):
            self.bookmanager.find_books_by_year(3000)

if __name__ == '__main__':
    unittest.main()