package service;

import model.Book;

public interface LibraryService {

    void addBook(Book book);

    Book searchBook(int bookId);

    void updateBookPrice(int bookId, double newPrice);

    void removeBook(int bookId);

    void issueBook(int bookId);

    void returnBook(int bookId);

    void displayAllBooks();

    void displayAvailableBooks();

    boolean containsBook(int bookId);

    int getBookCount();

    void clearLibrary();

    void countBooksByCategory();

    Book findCostliestBook();

    void sortBooksByTitle();

    void sortBooksByPrice();

    void demonstrateBookAsKey();
}