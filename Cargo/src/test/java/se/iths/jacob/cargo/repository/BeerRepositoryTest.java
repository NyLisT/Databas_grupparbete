package se.iths.jacob.cargo.repository;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.jacob.cargo.model.Beer;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;

@DataMongoTest
public class BeerRepositoryTest {

    @Autowired
    private BeerRepository beerRepository;

    @BeforeEach
    void setUp() {
        beerRepository.deleteAll();
    }

    @Test
    void saveAndFindBeer() {
        Beer beer = new Beer("5", "Carlsberg", "Lager");
        Beer savedBeer = beerRepository.save(beer);
        Optional<Beer> found = beerRepository.findById(savedBeer.getId());
    }

    @Test
    void testValidationRules() {
        Beer beer = new Beer(null, "Carlsberg", "Lager");

        assertThrows(DataIntegrityViolationException.class, () -> beerRepository.save(beer));
    }

}
