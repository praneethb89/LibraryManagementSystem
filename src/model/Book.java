package model;

import java.util.Objects;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private double price;
    private boolean issued;

    public Book() {
    }

    public Book(int bookId, String title, String author,
                String category, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.issued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Book book = (Book) obj;

        return bookId == book.bookId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId);
    }

    @Override
    public String toString() {

        return String.format(
                "Book ID : %d%n" +
                        "Title   : %s%n" +
                        "Author  : %s%n" +
                        "Category: %s%n" +
                        "Price   : %.2f%n" +
                        "Status  : %s",
                bookId,
                title,
                author,
                category,
                price,
                issued ? "Issued" : "Available"
        );
    }
}