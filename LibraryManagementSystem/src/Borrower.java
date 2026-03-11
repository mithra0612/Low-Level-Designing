import java.util.List;
import java.util.ArrayList;

public class Borrower {
    private int id;
    private String name;
    private List<Book> currentlyBorrowed;

    Borrower(int id, String name) {
        this.id = id;
        this.name = name;
        currentlyBorrowed = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBorrowed() {
        return currentlyBorrowed;
    }

    public void setName(String name) {
        this.name = name;
        System.out.println("Name is updated to " + name + ".");
    }

    public void addBook(Book book) {
        currentlyBorrowed.add(book);
        System.out.println("Book added successfully.");
    }

    public void removeBook(Book book) {
        currentlyBorrowed.remove(book);
        System.out.println("Book removed successfully.");
    }

    @Override
    public String toString() {
        return "ID : " + id + "\nName: " + name;
    }

}
