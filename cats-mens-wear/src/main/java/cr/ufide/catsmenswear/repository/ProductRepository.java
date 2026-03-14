package cr.ufide.catsmenswear.repository;

import cr.ufide.catsmenswear.entity.Product;
import java.util.*;

public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(String id);
    Product save(Product p);
    void deleteById(String id);
    List<Product> search(String text);
    List<Product> filter(String talla, String color);
}