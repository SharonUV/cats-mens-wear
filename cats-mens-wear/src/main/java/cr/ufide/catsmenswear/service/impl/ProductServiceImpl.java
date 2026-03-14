package cr.ufide.catsmenswear.service.impl;

import cr.ufide.catsmenswear.entity.Product;
import cr.ufide.catsmenswear.repository.ProductRepository;
import cr.ufide.catsmenswear.service.ProductService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override public List<Product> listAll() { return repo.findAll(); }
    @Override public Optional<Product> get(String id) { return repo.findById(id); }
    @Override public Product createOrUpdate(Product p) { return repo.save(p); }
    @Override public void delete(String id) { repo.deleteById(id); }
    @Override public List<Product> search(String text) { return repo.search(text); }
    @Override public List<Product> filter(String talla, String color) { return repo.filter(talla, color); }
}