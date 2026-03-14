package cr.ufide.catsmenswear.repository;

import cr.ufide.catsmenswear.entity.Design;
import java.util.*;

public interface DesignRepository {
    List<Design> findAll();
    Optional<Design> findById(String id);
    Design save(Design d);
    void deleteById(String id);
}