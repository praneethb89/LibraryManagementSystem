package service;

import exception.BookAlreadyExistsException;
import exception.BookAlreadyIssuedException;
import exception.BookAlreadyReturnedException;
import exception.BookNotFoundException;
import model.Book;
import util.BookComparators;

import java.util.HashMap;
import java.util.Map;

public class LibraryServiceImpl implements LibraryService {

    private final Map<Integer, Book> books;
    private final Map<Book, Integer> inventory;

    public LibraryServiceImpl() {
        books = new HashMap<>();
        inventory = new HashMap<>();
    }

    private Book getBookOrThrow(int bookId) {
        Book book = books.get(bookId);

        if (book == null) {
            throw new BookNotFoundException("Book with ID " + bookId + " not found.");
        }

        return book;
    }

    @Override
    public void addBook(Book book) {

        if (books.containsKey(book.getBookId())) {
            throw new BookAlreadyExistsException("Book with ID " + book.getBookId() + " already exists.");
        }

        books.put(book.getBookId(), book);
        inventory.put(book, 1);
    }

    @Override
    public Book searchBook(int bookId) {
        return getBookOrThrow(bookId);
    }

    @Override
    public void updateBookPrice(int bookId, double newPrice) {

        Book book = getBookOrThrow(bookId);
        book.setPrice(newPrice);
    }

    @Override
    public void removeBook(int bookId) {

        Book book = getBookOrThrow(bookId);

        books.remove(bookId);
        inventory.remove(book);
    }

    @Override
    public void issueBook(int bookId) {

        Book book = getBookOrThrow(bookId);

        if (book.isIssued()) {
            throw new BookAlreadyIssuedException("Book with ID " + bookId + " is already issued.");
        }

        book.setIssued(true);
    }

    @Override
    public void returnBook(int bookId) {

        Book book = getBookOrThrow(bookId);

        if (!book.isIssued()) {
            throw new BookAlreadyReturnedException("Book with ID " + bookId + " is already available.");
        }

        book.setIssued(false);
    }

    @Override
    public void displayAllBooks() {

        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        books.entrySet().forEach(entry -> {
            System.out.println(entry.getValue());
            System.out.println("------------------------------");
        });
    }

    @Override
    public void displayAvailableBooks() {

        boolean found = false;

        for (Book book : books.values()) {

            if (!book.isIssued()) {
                System.out.println(book);
                System.out.println("------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books are currently available.");
        }
    }

    @Override
    public boolean containsBook(int bookId) {
        return books.containsKey(bookId);
    }

    @Override
    public int getBookCount() {
        return books.size();
    }

    @Override
    public void clearLibrary() {
        books.clear();
        inventory.clear();
    }

    @Override
    public void countBooksByCategory() {

        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        Map<String, Integer> categoryCount = new HashMap<>();

        for (Book book : books.values()) {
            categoryCount.put(book.getCategory(), categoryCount.getOrDefault(book.getCategory(), 0) + 1);
        }

        categoryCount.forEach((category, count) -> System.out.println(category + " : " + count));
    }

    @Override
    public Book findCostliestBook() {

        if (books.isEmpty()) {
            throw new BookNotFoundException("Library is empty.");
        }

        Book costliestBook = null;

        for (Book book : books.values()) {

            if (costliestBook == null || book.getPrice() > costliestBook.getPrice()) {

                costliestBook = book;
            }
        }

        return costliestBook;
    }

    @Override
    public void sortBooksByTitle() {

        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        books.values().stream().sorted(BookComparators.BY_TITLE).forEach(book -> {
            System.out.println(book);
            System.out.println("------------------------------");
        });
    }

    @Override
    public void sortBooksByPrice() {

        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        books.values().stream().sorted(BookComparators.BY_PRICE).forEach(book -> {
            System.out.println(book);
            System.out.println("------------------------------");
        });
    }

    @Override
    public void demonstrateBookAsKey() {

        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        Book sampleBook = inventory.keySet().iterator().next();

        Book duplicateBook = new Book(sampleBook.getBookId(), sampleBook.getTitle(), sampleBook.getAuthor(), sampleBook.getCategory(), sampleBook.getPrice());

        System.out.println("Original Book HashCode  : " + sampleBook.hashCode());
        System.out.println("Duplicate Book HashCode : " + duplicateBook.hashCode());
        System.out.println("Equals                  : " + sampleBook.equals(duplicateBook));
        System.out.println("Quantity                : " + inventory.get(duplicateBook));
    }
}