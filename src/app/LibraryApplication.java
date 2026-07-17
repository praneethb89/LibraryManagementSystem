package app;

import exception.BookAlreadyExistsException;
import exception.BookAlreadyIssuedException;
import exception.BookAlreadyReturnedException;
import exception.BookNotFoundException;
import model.Book;
import service.LibraryService;
import service.LibraryServiceImpl;
import util.InputUtil;

public class LibraryApplication {

    private final LibraryService libraryService;

    public LibraryApplication() {
        libraryService = new LibraryServiceImpl();
    }

    public void start() {

        int choice;

        do {
            displayMenu();

            choice = InputUtil.readInt("Enter your choice: ");

            try {
                processChoice(choice);

            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 0);

        InputUtil.closeScanner();
        System.out.println("Application closed.");
    }

    private void processChoice(int choice) {

        switch (choice) {

            case 1:
                addBook();
                break;

            case 2:
                searchBook();
                break;

            case 3:
                updatePrice();
                break;

            case 4:
                issueBook();
                break;

            case 5:
                returnBook();
                break;

            case 6:
                removeBook();
                break;

            case 7:
                libraryService.displayAllBooks();
                break;

            case 8:
                libraryService.displayAvailableBooks();
                break;

            case 9:
                System.out.println("Total Books: " + libraryService.getBookCount());
                break;

            case 10:
                libraryService.clearLibrary();
                System.out.println("Library cleared.");
                break;

            case 11:
                libraryService.countBooksByCategory();
                break;

            case 12:
                System.out.println(libraryService.findCostliestBook());
                break;

            case 13:
                libraryService.sortBooksByTitle();
                break;

            case 14:
                libraryService.sortBooksByPrice();
                break;

            case 15:
                libraryService.demonstrateBookAsKey();
                break;

            case 0:
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    private void addBook() {

        int id = InputUtil.readInt("Enter Book ID: ");
        String title = InputUtil.readString("Enter Title: ");
        String author = InputUtil.readString("Enter Author: ");
        String category = InputUtil.readString("Enter Category: ");
        double price = InputUtil.readDouble("Enter Price: ");

        Book book = new Book(
                id,
                title,
                author,
                category,
                price
        );

        libraryService.addBook(book);

        System.out.println("Book added successfully.");
    }

    private void searchBook() {

        int id = InputUtil.readInt("Enter Book ID: ");

        System.out.println(
                libraryService.searchBook(id)
        );
    }

    private void updatePrice() {

        int id = InputUtil.readInt("Enter Book ID: ");
        double price = InputUtil.readDouble("Enter New Price: ");

        libraryService.updateBookPrice(id, price);

        System.out.println("Price updated.");
    }

    private void issueBook() {

        int id = InputUtil.readInt("Enter Book ID: ");

        libraryService.issueBook(id);

        System.out.println("Book issued.");
    }

    private void returnBook() {

        int id = InputUtil.readInt("Enter Book ID: ");

        libraryService.returnBook(id);

        System.out.println("Book returned.");
    }

    private void removeBook() {

        int id = InputUtil.readInt("Enter Book ID: ");

        libraryService.removeBook(id);

        System.out.println("Book removed.");
    }

    private void displayMenu() {

        System.out.println();
        System.out.println("===== ABC PUBLIC LIBRARY =====");
        System.out.println("1. Add Book");
        System.out.println("2. Search Book");
        System.out.println("3. Update Price");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Remove Book");
        System.out.println("7. Display All Books");
        System.out.println("8. Display Available Books");
        System.out.println("9. Count Books");
        System.out.println("10. Clear Library");
        System.out.println("11. Count Category Wise");
        System.out.println("12. Find Costliest Book");
        System.out.println("13. Sort By Title");
        System.out.println("14. Sort By Price");
        System.out.println("15. Book HashMap Key Demo");
        System.out.println("0. Exit");
    }
}