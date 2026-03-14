package cr.ufide.catsmenswear.service.impl;

import cr.ufide.catsmenswear.entity.Design;
import cr.ufide.catsmenswear.repository.DesignRepository;
import cr.ufide.catsmenswear.service.DesignService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class DesignServiceImpl implements DesignService {

    private final DesignRepository repo;

    public DesignServiceImpl(DesignRepository repo) {
        this.repo = repo;
    }

    @Override public List<Design> listAll() { return repo.findAll(); }
    @Override public Optional<Design> get(String id) { return repo.findById(id); }
    @Override public Design createOrUpdate(Design d) { return repo.save(d); }
    @Override public void delete(String id) { repo.deleteById(id); }
}