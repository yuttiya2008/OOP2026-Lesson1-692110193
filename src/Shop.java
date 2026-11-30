// Task 5 (Part B - Lesson 2): a shop with an array of Products
public class Shop {
    // TODO 1: fields
    String name;
    Product[] items;
    int count;

    // TODO 2: Constructor
    Shop(String name) {
        this.name = name;
        this.items = new Product[5];
        this.count = 0;
    }

    // TODO 3: boolean addProduct(Product p)
    boolean addProduct(Product p) {
        if (count == items.length) {
            return false;
        }
        items[count] = p;
        count++;
        return true;
    }

    // TODO 4: double totalStockValue()
    double totalStockValue() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += items[i].totalValue();
        }
        return sum;
    }

    // TODO 5: Product findByCode(String code)
    Product findByCode(String code) {
        for (int i = 0; i < count; i++) {
            if (items[i].code.equals(code)) {
                return items[i];
            }
        }
        return null;
    }

    // TODO 6: void printAll()
    void printAll() {
        for (int i = 0; i < count; i++) {
            items[i].printInfo();
        }
    }

    // TODO 7: void printSummary()
    void printSummary() {
        System.out.println("Shop: " + name + " (" + count + " products)");
        System.out.println("Total stock value: " + totalStockValue() + " THB");
    }
}