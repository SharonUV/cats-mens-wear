package cr.ufide.catsmenswear.service;

import cr.ufide.catsmenswear.entity.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> listAll();
    Optional<Product> get(String id);
    Product createOrUpdate(Product p);
    void delete(String id);
    List<Product> search(String text);
    List<Product> filter(String talla, String color);
}