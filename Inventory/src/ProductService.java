import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public void initialProducts() {
        products.add(new Product(101, "Laptop", "Electronics", 1200, 5));
        products.add(new Product(102, "Mouse", "Electronics", 25, 50));
        products.add(new Product(103, "Keyboard", "Electronics", 75, 20));
        products.add(new Product(104, "Rice", "Food", 30, 100));
        products.add(new Product(105, "Coffee", "Food", 15, 0));
        products.add(new Product(106, "Chair", "Furniture", 150, 10));
        products.add(new Product(107, "Table", "Furniture", 250, 4));
        products.add(new Product(108, "Monitor", "Electronics", 300, 8));
        products.add(new Product(109, "Tea", "Food", 10, 40));
        products.add(new Product(110, "Desk", "Furniture", 200, 0));
    }

    // 1. Add product (reject duplicate ID)
    public boolean addProduct(Product product) {
        if (getProductById(product.getId()).isPresent()) {
            return false;
        }
        products.add(product);
        return true;
    }

    // 2. Get safe copy & display all
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public void displayAllProducts() {
        for (Product product : products) {
            product.displayProduct();
        }
    }

    // 3. Search by ID using Stream + Optional
    public Optional<Product> getProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    // 4. Update existing product
    public boolean updateProduct(Product p) {
        Optional<Product> found = getProductById(p.getId());

        if (found.isPresent()) {
            Product oldProduct = found.get();
            oldProduct.setName(p.getName());
            oldProduct.setCategory(p.getCategory());
            oldProduct.setPrice(p.getPrice());
            oldProduct.setQuantity(p.getQuantity());
            return true;
        }
        return false;
    }

    // 5. Delete product
    public boolean deleteProduct(int id) {
        return products.removeIf(p -> p.getId() == id);
    }

    // 6. Filter by category
    public void filterByCategory(String category) {
        products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .forEach(Product::displayProduct);
    }

    // 7. Sort by price
    public void sortByPrice() {
        products.stream()
                .sorted((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .forEach(Product::displayProduct);
    }

    // 8. Most expensive
    public void findMostExpensive() {
        products.stream()
                .max((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .ifPresent(Product::displayProduct);
    }

    // 9. Cheapest
    public void findCheapest() {
        products.stream()
                .min((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .ifPresent(Product::displayProduct);
    }

    // 10. Total inventory value
    public double totalInventoryValue() {
        return products.stream()
                .mapToDouble(Product::getTotalValue)
                .sum();
    }

    // 11. Average price
    public double averagePrice() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0);
    }

    // 12. Group by category
    public void groupByCategory() {
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));

        grouped.forEach((category, list) -> {
            System.out.println("\nCategory: " + category);
            list.forEach(Product::displayProduct);
        });
    }

    // 13. Out of stock
    public void outOfStock() {
        products.stream()
                .filter(p -> p.getQuantity() == 0)
                .forEach(Product::displayProduct);
    }

    // 14. Low stock (quantity < 10)
    public void lowStock() {
        products.stream()
                .filter(p -> p.getQuantity() > 0 && p.getQuantity() < 10)
                .forEach(Product::displayProduct);
    }

    // 15. Statistics
    public void displayStatistics() {
        System.out.println("Total Products: " + getProductCount());
        System.out.println("Total Quantity: " + products.stream().mapToInt(Product::getQuantity).sum());
        System.out.printf("Total Inventory Value: %.2f%n", totalInventoryValue());
        System.out.printf("Average Price: %.2f%n", averagePrice());
        System.out.println("Out-of-Stock Products: " + products.stream().filter(p -> p.getQuantity() == 0).count());

        System.out.println("--- Category Counts ---");
        Map<String, Long> counts = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
        counts.forEach((cat, count) -> System.out.println(cat + ": " + count));
    }

    public int getProductCount() {
        return products.size();
    }
}