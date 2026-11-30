// Task 6 (Part B - Lesson 2)
public class Main {
    public static void main(String[] args) {
        // 1. Create the book with a constructor: Java Basics by Suda, 2024, isbn 978-0001
        Book b = new Book("978-0001", "Java Basics", "Suda", 2024);

        // 2. Create shop "Campus Store" and add 3 products (use constructors, no dot assignment):
        Shop shop = new Shop("Campus Store");
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "General");
        Product p2 = new Product("P002", "Pen", 15.0, 50, "General");
        Product p3 = new Product("P003", "Bag", 250.0, 2, "General");

        shop.addProduct(p1);
        shop.addProduct(p2);
        shop.addProduct(p3);

        // 3. Print the book's printInfo(), then P001's printInfo(), then the shop's printSummary()
        b.printInfo();
        p1.printInfo();
        shop.printSummary();
    }
}