package cr.ufide.catsmenswear.repository.impl;

import cr.ufide.catsmenswear.entity.Design;
import cr.ufide.catsmenswear.repository.DesignRepository;

import java.util.*;

public class InMemoryDesignRepository implements DesignRepository {
    private final Map<String, Design> data = new HashMap<>();

    public InMemoryDesignRepository() {
        seed("Gato Ninja", "https://picsum.photos/seed/ninja-cat/200");
        seed("Gato Surf", "https://picsum.photos/seed/surf-cat/200");
        seed("Gato Pixel", "https://picsum.photos/seed/pixel-cat/200");
        seed("Gato Samurai", "https://picsum.photos/seed/samurai-cat/200");
        seed("Gato Rockero", "https://picsum.photos/seed/rock-cat/200");
    }

    private void seed(String name, String thumb) {
        Design d = new Design();
        d.setName(name);
        d.setThumbnailUrl(thumb);
        data.put(d.getId(), d);
    }

    @Override public List<Design> findAll() { return new ArrayList<>(data.values()); }
    @Override public Optional<Design> findById(String id) { return Optional.ofNullable(data.get(id)); }
    @Override public Design save(Design d) { data.put(d.getId(), d); return d; }
    @Override public void deleteById(String id) { data.remove(id); }
}