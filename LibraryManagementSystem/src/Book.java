import java.time.LocalDate;

public class Book {
    private int id;
    private String bookName;
    private String authorName;
    private Status status;
    private LocalDate dueDate;
    static int counter = 0;

    Book(String bookName, String authorName) {
        counter++;
        this.id = counter;
        this.bookName = bookName;
        this.authorName = authorName;
        status = Status.Available;
    }

    public void setDueDate() {
        LocalDate today = LocalDate.now();
        dueDate = today.plusDays(30);
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setBookName(String newBookName) {
        bookName = newBookName;
        System.out.println("Book name updated.");
    }

    public void setAuthorName(String newAuthorName) {
        authorName = newAuthorName;
        System.out.println("Author name updated.");
    }

    public void setStatus(Status status) {
        this.status = status;
        System.out.println("Status updated to :" + status);
    }

    public void extendDueDate() {
        dueDate = dueDate.plusDays(10);
        System.out.println("New Due Date: " + dueDate);
    }

    public String toString() {
        return "ID : " + id + "\n" + "Book Name: " + bookName + "\n" + "Author Name: " +
                authorName + "\n" + "Status : " + status + "\n";
    }
}
