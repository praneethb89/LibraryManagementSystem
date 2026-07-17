package util;

import model.Book;

import java.util.Comparator;

public class BookComparators {

    private BookComparators() {
    }

    public static final Comparator<Book> BY_TITLE =
            Comparator.comparing(Book::getTitle);

    public static final Comparator<Book> BY_PRICE =
            Comparator.comparingDouble(Book::getPrice);
}