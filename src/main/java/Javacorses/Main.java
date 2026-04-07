package Javacorses;

public class Main {

    public static void main(String[] args) {

        ProductCatalog catalog = new ProductCatalog();

        try {

            Product p1 = new Product(1L, "Laptop", 1200.0, true);
            Product p2 = new Product(2L, "Phone", 800.0, true);
            Product p3 = new Product(3L, "Mouse", 25.0, false);

            catalog.addProduct(p1);
            catalog.addProduct(p2);
            catalog.addProduct(p3);

            System.out.println("Find by ID = 2");
            Product found = catalog.findById(2L);

            if (found != null) {
                System.out.println(found.getName() + " - $" + found.getPrice());
            }

            System.out.println("\nProducts between $20 and $900:");

            Product[] range = catalog.findByPriceRange(20, 900);

            for (Product p : range) {
                System.out.println(p.getName() + " - $" + p.getPrice());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Invalid example
        try {
            Product invalid = new Product(4L, "", -10, true);
        } catch (IllegalArgumentException e) {
            System.out.println("\nInvalid product rejected: " + e.getMessage());
        }
    }
}