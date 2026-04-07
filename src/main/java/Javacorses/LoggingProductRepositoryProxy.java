package Javacorses;

import java.util.List;
import java.util.Optional;

public class LoggingProductRepositoryProxy implements ProductRepository {

    private final ProductRepository repository;

    public LoggingProductRepositoryProxy(ProductRepository repository) {
        this.repository = repository;
    }

    private void logExecution(String methodName, long startTime) {
        long duration = System.nanoTime() - startTime;
        System.out.println(methodName + " executed in " + duration + " ns");
    }

    @Override
    public Optional<Product> findById(Long id) {
        long start = System.nanoTime();
        System.out.println("Calling findById with id=" + id);

        try {
            return repository.findById(id);
        } finally {
            logExecution("findById", start);
        }
    }

    @Override
    public List<Product> findAll() {
        long start = System.nanoTime();
        System.out.println("Calling findAll");

        try {
            return repository.findAll();
        } finally {
            logExecution("findAll", start);
        }
    }

    @Override
    public Product save(Product product) {
        long start = System.nanoTime();
        System.out.println("Calling save for product id=" + product.getId());

        try {
            return repository.save(product);
        } finally {
            logExecution("save", start);
        }
    }

    @Override
    public void delete(Long id) {
        long start = System.nanoTime();
        System.out.println("Calling delete with id=" + id);

        try {
            repository.delete(id);
        } finally {
            logExecution("delete", start);
        }
    }
}