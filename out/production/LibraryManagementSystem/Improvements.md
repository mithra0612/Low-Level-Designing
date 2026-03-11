# Library Management System – Improvement Notes

This README focuses only on **improving the current implementation** without rewriting the entire codebase.

---

# What Is Already Good

Your implementation already includes several strong design decisions:

* Clear separation of classes:

    * `Book`
    * `Borrower`
    * `LibraryService`
* Proper use of `enum` for book status
* Good use of getters, setters, and `toString()`
* Basic library operations are well covered:

    * add/update/remove book
    * add/update/delete borrower
    * borrow/return book
    * display books

---

# Improvements to Make

## 1. Do Not Remove Elements Inside Enhanced For-Loop

This occurs in methods like:

* `removeBook()`
* `deleteBorrower()`

Currently, items are removed from an `ArrayList` inside a **for-each loop**.

### Why Improve This?

Doing so can cause runtime issues such as:

`ConcurrentModificationException`

### Better Approach

Use one of the following instead:

* A normal indexed `for` loop
* An `Iterator`

---

## 2. Fix the `found` Logic in `borrowBook()`

Currently, if the book exists but is already borrowed, the program may print both:

* `Book is currently not available.`
* `Book doesn't exist.`

### Why Improve This?

The book **does exist** — it is simply unavailable.

### Better Approach

Set `found = true` **as soon as the book name matches**, even if it is currently borrowed.

---

## 3. Handle `dueDate` Safely in `returnBook()`

In `returnBook()` you compare:

```java
LocalDate.now().isAfter(book.getDueDate())
```

### Why Improve This?

If `dueDate` is `null`, this may cause a:

`NullPointerException`

### Better Approach

Check that `dueDate` is not null before comparing:

```java
if (book.getDueDate() != null && LocalDate.now().isAfter(book.getDueDate())) {
    // logic
}
```

---

## 4. Prefer Searching by Unique ID Instead of Book Name

Many operations currently search using `bookName`.

### Why Improve This?

Multiple books can share the same name.

### Better Approach

Use unique identifiers:

* `bookId` for books
* `borrowerId` for borrowers

Book names can still be displayed, but **internal operations should use IDs**.

---

## 5. Check Whether Borrower Already Has the Book

In `borrowBook()`, the borrower could receive the **same book reference again** if the logic grows later.

### Why Improve This?

Prevents duplicate records and keeps borrower data reliable.

### Better Approach

Before adding to `currentlyBorrowed`, verify that the book is not already present.

---

## 6. Reset or Manage Due Date Properly on Return

When a book is returned, the status changes to **Available**, but the **due date remains unchanged**.

### Why Improve This?

Old due dates may cause confusion later.

### Better Approach

Clear or reset the due date when returning a book:

```java
book.setDueDate(null);
```

Alternatively, design a separate **issue/return history system**.

---

## 7. Improve Constructor Visibility

Current constructors are **package-private**:

```java
Borrower(int id, String name)
Book(String bookName, String authorName)
```

### Why Improve This?

If these classes are used from another package, object creation will fail.

### Better Approach

Make constructors `public` when appropriate.

---

## 8. Use Consistent Naming Conventions

Examples in your code:

* `bookName`
* `authorName`
* `currentlyBorrowed`

These are good.

However, methods like:

```java
getBorrowed()
```

could be more descriptive.

### Better Approach

Use clearer names such as:

```java
getCurrentlyBorrowedBooks()
```

This is optional but improves readability.

---

## 9. Avoid Printing Inside Model Classes

Methods like:

* `setName()`
* `setStatus()`
* `setBookName()`
* `addBook()`
* `removeBook()`

currently print messages directly.

### Why Improve This?

Model/entity classes should remain focused on **data and behavior**, not UI/output.

### Better Approach

Let the following handle messages:

* `LibraryService`
* `Main` class

Keep `Book` and `Borrower` mainly for **data representation and logic**.

---

## 10. Consider Adding Validation

Currently there is no validation for:

* Empty borrower name
* Empty book name
* Empty author name
* Invalid IDs

### Why Improve This?

Prevents invalid or corrupted data from entering the system.

### Better Approach

Add simple validation before creating or updating objects.

---

# Most Important Fixes First

If you only improve the **most critical parts first**, prioritize these:

1. Fix removal from `ArrayList` inside a for-each loop
2. Fix `found` logic in `borrowBook()`
3. Add null check for `dueDate` in `returnBook()`
4. Prefer **ID-based search** instead of name-based search

---

# Final Note

Your current implementation is a **good beginner-level OOP design**.

It **does not require a full rewrite**.

The main improvements needed are:

* Safer list handling
* Better search logic
* Null safety
* Clearer separation of logic and output

These changes will significantly strengthen the code **without altering your overall structure**.
