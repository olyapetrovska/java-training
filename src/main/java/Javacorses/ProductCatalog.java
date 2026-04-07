package Javacorses;
import java.util.*;
import java.util.stream.Collectors;

public class ProductCatalog {

    private Map<Long, Product> products = new HashMap<>();

    public void addProduct(Product p) {
        if (p == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        if (products.containsKey(p.getId())) {
            throw new IllegalArgumentException("Product with id already exists");
        }

        products.put(p.getId(), p);
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    public List<Product> findInStock() {
        List<Product> list = products.values()
                .stream()
                .filter(Product::isInStock)
                .collect(Collectors.toList());

        return Collections.unmodifiableList(list);
    }

    public List<Product> findSortedByPrice() {
        List<Product> list = products.values()
                .stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .collect(Collectors.toList());

        return Collections.unmodifiableList(list);
    }

    public Map<Boolean, List<Product>> groupByAvailability() {

        Map<Boolean, List<Product>> map = products.values()
                .stream()
                .collect(Collectors.groupingBy(Product::isInStock));

        map.replaceAll((k, v) -> Collections.unmodifiableList(v));

        return Collections.unmodifiableMap(map);
    }

    public Optional<Product> findCheapest() {
        return products.values()
                .stream()
                .min(Comparator.comparingDouble(Product::getPrice));
    }

    public double getTotalValue() {
        return products.values()
                .stream()
                .filter(Product::isInStock)
                .mapToDouble(Product::getPrice)
                .sum();
    }
}