import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();
        service.initialProducts();

        int choice;

        do {
            System.out.println("================================");
            System.out.println("    PRODUCT INVENTORY SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("--------------------------------");
            System.out.println("6. Filter by Category");
            System.out.println("7. Sort by Price");
            System.out.println("8. Most Expensive Product");
            System.out.println("9. Cheapest Product");
            System.out.println("10. Total Inventory Value");
            System.out.println("11. Average Product Price");
            System.out.println("12. Group by Category");
            System.out.println("13. Out-of-Stock Products");
            System.out.println("14. Low-Stock Products");
            System.out.println("15. Product Statistics");
            System.out.println("0. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (service.getProductById(id).isPresent()) {
                        System.out.println("ID already exists!");
                    } else {
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        if (price <= 0 || quantity < 0) {
                            System.out.println("Invalid price or quantity!");
                        } else {
                            service.addProduct(new Product(id, name, category, price, quantity));
                            System.out.println("Product added!");
                        }
                    }
                    break;

                case 2:
                    System.out.println("All Products:");
                    service.displayAllProducts();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int searchID = sc.nextInt();

                    Optional<Product> found = service.getProductById(searchID);
                    if (found.isPresent()) {
                        System.out.println("Product found:");
                        found.get().displayProduct();
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateID = sc.nextInt();
                    sc.nextLine();

                    if (service.getProductById(updateID).isEmpty()) {
                        System.out.println("Product not found!");
                    } else {
                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Category: ");
                        String newCategory = sc.nextLine();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter New Quantity: ");
                        int newQuantity = sc.nextInt();

                        if (newPrice <= 0 || newQuantity < 0) {
                            System.out.println("Invalid price or quantity!");
                        } else {
                            service.updateProduct(new Product(updateID, newName, newCategory, newPrice, newQuantity));
                            System.out.println("Product updated successfully!");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int deleteID = sc.nextInt();

                    if (service.deleteProduct(deleteID)) {
                        System.out.println("Product deleted successfully!");
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Category: ");
                    String filterCategory = sc.nextLine();
                    System.out.println("Filtered Products:");
                    service.filterByCategory(filterCategory);
                    break;

                case 7:
                    System.out.println("Products sorted by Price:");
                    service.sortByPrice();
                    break;

                case 8:
                    System.out.println("Most expensive product:");
                    service.findMostExpensive();
                    break;

                case 9:
                    System.out.println("Cheapest Product:");
                    service.findCheapest();
                    break;

                case 10:
                    System.out.printf("Total Inventory Value: %.2f%n", service.totalInventoryValue());
                    break;

                case 11:
                    System.out.printf("Average Product Price: %.2f%n", service.averagePrice());
                    break;

                case 12:
                    System.out.println("Products grouped by Category:");
                    service.groupByCategory();
                    break;

                case 13:
                    System.out.println("Out of stock Products:");
                    service.outOfStock();
                    break;

                case 14:
                    System.out.println("Low stock Products:");
                    service.lowStock();
                    break;

                case 15:
                    System.out.println("Product Statistics:");
                    service.displayStatistics();
                    break;

                case 0:
                    System.out.println("Thank You for using the System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}