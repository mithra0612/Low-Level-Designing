import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService library = new LibraryService();

        Borrower borrower = null;

        boolean run = true;

        while (run) {

            System.out.println("\n------ LIBRARY MANAGEMENT ------");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Update Book Name");
            System.out.println("4. Update Book Name and Author");
            System.out.println("5. Add Borrower");
            System.out.println("6. Delete Borrower");
            System.out.println("7. Update Borrower");
            System.out.println("8. Display All Books");
            System.out.println("9. Display Available Books");
            System.out.println("10. Display Borrowed Books");
            System.out.println("11. Display Borrowers");
            System.out.println("12. Borrow Book");
            System.out.println("13. Return Book");
            System.out.println("14. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter book name: ");
                    String bookName = sc.nextLine();

                    System.out.print("Enter author name: ");
                    String authorName = sc.nextLine();

                    library.addBook(bookName, authorName);
                    break;

                case 2:
                    System.out.print("Enter book name to remove: ");
                    String removeName = sc.nextLine();

                    library.removeBook(removeName);
                    break;

                case 3:
                    System.out.print("Enter current book name: ");
                    String oldBookName = sc.nextLine();

                    System.out.print("Enter new book name: ");
                    String newBookName = sc.nextLine();

                    library.updateBook(oldBookName, newBookName);
                    break;

                case 4:
                    System.out.print("Enter current book name: ");
                    String oldName = sc.nextLine();

                    System.out.print("Enter new book name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new author name: ");
                    String newAuthor = sc.nextLine();

                    library.updateBook(oldName, newName, newAuthor);
                    break;

                case 5:
                    System.out.print("Enter borrower id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter borrower name: ");
                    String name = sc.nextLine();

                    library.addBorrower(id, name);

                    borrower = new Borrower(id, name);
                    break;

                case 6:
                    System.out.print("Enter borrower id to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    library.deleteBorrower(deleteId);
                    break;

                case 7:
                    System.out.print("Enter borrower id to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String updatedName = sc.nextLine();

                    library.updateBorrower(updateId, updatedName);
                    break;

                case 8:
                    library.displayAllBooks();
                    break;

                case 9:
                    library.displayAvailableBooks();
                    break;

                case 10:
                    library.displayBorrowedBooks();
                    break;

                case 11:
                    library.displayBorrowers();
                    break;

                case 12:
                    if (borrower == null) {
                        System.out.println("Add a borrower first.");
                        break;
                    }

                    System.out.print("Enter book name to borrow: ");
                    String borrowBook = sc.nextLine();

                    library.borrowBook(borrower, borrowBook);
                    break;

                case 13:
                    if (borrower == null) {
                        System.out.println("Add a borrower first.");
                        break;
                    }

                    System.out.print("Enter book name to return: ");
                    String returnBook = sc.nextLine();

                    library.returnBook(borrower, returnBook);
                    break;

                case 14:
                    run = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}