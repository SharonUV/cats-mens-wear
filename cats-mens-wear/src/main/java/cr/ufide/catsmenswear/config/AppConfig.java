package cr.ufide.catsmenswear.config;

import cr.ufide.catsmenswear.repository.DesignRepository;
import cr.ufide.catsmenswear.repository.ProductRepository;
import cr.ufide.catsmenswear.repository.impl.InMemoryDesignRepository;
import cr.ufide.catsmenswear.repository.impl.InMemoryProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ProductRepository productRepository() {
        return new InMemoryProductRepository();
    }

    @Bean
    public DesignRepository designRepository() {
        return new InMemoryDesignRepository();
    }
}