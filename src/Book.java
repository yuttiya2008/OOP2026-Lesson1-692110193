public class Book {
    // ===== Part A - Lesson 1 (Task 2) =====
    // TODO 1: fields
    String isbn;
    String title;
    String author;
    int year;
    boolean available = true;

    // TODO 2: void printInfo() prints exactly: Java Basics by Suda (2024)
    void printInfo() {
        System.out.println(title + " by " + author + " (" + year + ")");
    }

    // TODO 3: boolean isAvailable() returns available
    boolean isAvailable() {
        return available;
    }

    // TODO 4: void borrow() sets available to false
    void borrow() {
        available = false;
    }

    // TODO 5: void returnBook() sets available to true
    void returnBook() {
        available = true;
    }

    // ===== Part B - Lesson 2 (Task 4) =====
    // TODO 6: Book(String isbn, String title, String author, int year)
    Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    // TODO 7: Book(String title, String author, int year)
    Book(String title, String author, int year) {
        this("N/A", title, author, year);
    }

    // TODO 8: Book()
    Book() {
        this("N/A", "Untitled", "Unknown", 0);
    }
}