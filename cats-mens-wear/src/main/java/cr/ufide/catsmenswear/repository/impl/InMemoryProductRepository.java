package cr.ufide.catsmenswear.repository.impl;

import cr.ufide.catsmenswear.entity.Product;
import cr.ufide.catsmenswear.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<String, Product> data = new HashMap<>();

    public InMemoryProductRepository() {
        seed("Camisa Básica", "Camisa", "https://picsum.photos/seed/camisa/600", "14900");
        seed("Sueta Capucha", "Sueta", "https://picsum.photos/seed/sueta/600", "24900");
        seed("Camiseta Gato", "Camisa", "https://picsum.photos/seed/gato/600", "17900");
    }

    private void seed(String name, String category, String img, String price) {
        Product p = new Product();
        p.setName(name);
        p.setCategory(category);
        p.setImageUrl(img);
        p.setPrice(new BigDecimal(price));
        data.put(p.getId(), p);
    }

    @Override public List<Product> findAll() { return new ArrayList<>(data.values()); }
    @Override public Optional<Product> findById(String id) { return Optional.ofNullable(data.get(id)); }
    @Override public Product save(Product p) { data.put(p.getId(), p); return p; }
    @Override public void deleteById(String id) { data.remove(id); }

    @Override public List<Product> search(String text) {
        if (text == null || text.isBlank()) return findAll();
        String q = text.toLowerCase();
        return data.values().stream()
            .filter(p -> p.getName().toLowerCase().contains(q))
            .collect(Collectors.toList());
    }

    @Override public List<Product> filter(String talla, String color) {
        return findAll(); // Simulado
    }
}