package Javacorses;
public class Main {

    public static void main(String[] args) {

        ProductRepository repository =
                new LoggingProductRepositoryProxy(
                        new InMemoryProductRepository()
                );

        Product p1 = new Product(1L, "Laptop", 1200, true);
        Product p2 = new Product(2L, "Phone", 800, true);

        repository.save(p1);
        repository.save(p2);

        repository.findById(1L)
                .ifPresent(p -> System.out.println("Found: " + p.getName()));

        System.out.println("All products: " + repository.findAll().size());

        repository.delete(2L);

        try {
            repository.delete(10L);
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}