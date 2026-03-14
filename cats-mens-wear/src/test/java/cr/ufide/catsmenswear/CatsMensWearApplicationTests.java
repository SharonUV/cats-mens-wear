package cr.ufide.catsmenswear;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Test mínimo que arranca el contexto sin tocar BD/JPA.
 * NOTA: Al no tener dependencias de JPA en el POM, no intentará configurar DataSource.
 */
@SpringBootTest
class CatsMensWearApplicationTests {

    @Test
    void contextLoads() {
        // Si el contexto arranca, este test pasa.
        // (Sin JPA ni DataSource en el POM, no intentará levantar la BD)
    }
}