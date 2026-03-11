import java.time.LocalDate;
import java.util.ArrayList;


public class LibraryService {
    private ArrayList<Borrower> borrowers = new ArrayList<>();
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(String bookName, String authorName) {
        Book book = new Book(bookName, authorName);
        books.add(book);
        System.out.println("Book added to the library.");
    }

    public void removeBook(String bookName) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookName().equals(bookName)) {
                books.remove(book);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book Not Found.");
        } else {
            System.out.println("Book is deleted.");
        }
    }

    public void updateBook(String bookName, String newBookName) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookName().equals(bookName)) {
                found = true;
                book.setBookName(newBookName);
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }
    }

    public void updateBook(String bookName, String newBookName, String newAuthorName) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookName().equals(bookName)) {
                found = true;
                book.setBookName(newBookName);
                book.setAuthorName(newAuthorName);
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }
    }

    public void addBorrower(int id, String name) {
        Borrower borrower = new Borrower(id, name);
        borrowers.add(borrower);
        System.out.println("Borrower Added.");
    }

    public void deleteBorrower(int id) {
        boolean found = false;
        for (Borrower borrower : borrowers) {
            if (borrower.getId() == id) {
                found = true;
                borrowers.remove(borrower);
                break;
            }
        }
        if (!found) {
            System.out.println("Borrower does not exist.");
        } else {
            System.out.println("Borrower deleted from the library.");
        }
    }

    public void updateBorrower(int id, String newName) {
        boolean found = false;
        for (Borrower borrower : borrowers) {
            if (borrower.getId() == id) {
                found = true;
                borrower.setName(newName);
                break;
            }
        }
        if (!found) {
            System.out.println("Borrower does not exist.");
        }
    }

    public void displayBorrowers() {
        for (Borrower borrower : borrowers) {
            System.out.println(borrower);
        }
    }

    public void displayAvailableBooks() {
        for (Book book : books) {
            if (book.getStatus() == Status.Available) {
                System.out.println("-----------------------");
                System.out.println(book);
                System.out.println("-----------------------");
            }
        }
    }

    public void displayAllBooks() {
        for (Book book : books) {
            System.out.println("-----------------------");
            System.out.println(book);
            System.out.println("-----------------------");
        }
    }

    public void displayBorrowedBooks() {
        for (Book book : books) {
            if (book.getStatus() == Status.Borrowed) {
                System.out.println("-----------------------");
                System.out.println(book);
                System.out.println("-----------------------");
            }
        }
    }

    public void borrowBook(Borrower borrower, String bookName) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookName().equals(bookName)) {
                if (book.getStatus() == Status.Available) {
                    found = true;
                    book.setStatus(Status.Borrowed);
                    borrower.addBook(book);
                    book.setDueDate();
                    System.out.println("Book is borrowed. Due date is  " + book.getDueDate());
                } else {
                    System.out.println("Book is currently not available.");
                }
                break;
            }
        }
        if (!found) {
            System.out.println("Book doesn't exist.");
        }
    }

    public void returnBook(Borrower borrower, String bookName) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookName().equals(bookName)) {
                found = true;
                book.setStatus(Status.Available);
                borrower.removeBook(book);
                if (LocalDate.now().isAfter(book.getDueDate())) {
                    System.out.println("Returning book late. PENALTY!");
                }
                break;
            }
        }
        if (!found) {
            System.out.println("Book doesn't exist.");
        }
    }

}
