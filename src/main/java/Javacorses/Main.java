package Javacorses;
public class Main {

    public static void main(String[] args) {

        ProductCatalog catalog = new ProductCatalog();

        catalog.addProduct(new Product(1L, "Laptop", 1500, true));
        catalog.addProduct(new Product(2L, "Phone", 800, true));
        catalog.addProduct(new Product(3L, "Mouse", 30, false));
        catalog.addProduct(new Product(4L, "Keyboard", 70, true));

        // findById
        catalog.findById(2L)
                .ifPresent(p -> System.out.println("Found: " + p.getName()));

        // in stock
        System.out.println("\nIn stock:");
        catalog.findInStock()
                .forEach(p -> System.out.println(p.getName()));

        // sorted
        System.out.println("\nSorted by price:");
        catalog.findSortedByPrice()
                .forEach(p -> System.out.println(p.getName() + " $" + p.getPrice()));

        // grouped
        System.out.println("\nGrouped by availability:");
        catalog.groupByAvailability()
                .forEach((k, v) -> System.out.println(k + " -> " + v.size()));

        // cheapest
        catalog.findCheapest()
                .ifPresent(p -> System.out.println("\nCheapest: " + p.getName()));

        // total value
        System.out.println("\nTotal value in stock: $" + catalog.getTotalValue());
    }
}