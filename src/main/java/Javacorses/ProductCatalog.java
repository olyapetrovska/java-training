package Javacorses;

import java.util.ArrayList;
import java.util.List;

public class ProductCatalog {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        if (p == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        products.add(p);
    }

    public Product findById(Long id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public Product[] findByPriceRange(double min, double max) {

        if (min < 0 || max < 0) {
            throw new IllegalArgumentException("Price range must be positive");
        }

        List<Product> result = new ArrayList<>();

        for (Product p : products) {
            if (p.getPrice() >= min && p.getPrice() <= max) {
                result.add(p);
            }
        }

        return result.toArray(new Product[0]);
    }
}