package se.iths.jacob.cargo.repository;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import se.iths.jacob.cargo.model.Beer;

import java.util.Optional;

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

}
