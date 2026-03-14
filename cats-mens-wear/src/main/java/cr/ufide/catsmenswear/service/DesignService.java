package cr.ufide.catsmenswear.service;

import cr.ufide.catsmenswear.entity.Design;
import java.util.List;
import java.util.Optional;

public interface DesignService {
    List<Design> listAll();
    Optional<Design> get(String id);
    Design createOrUpdate(Design d);
    void delete(String id);
}