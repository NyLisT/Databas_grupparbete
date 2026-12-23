package se.iths.jacob.cargo.repository;

import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.jacob.cargo.model.Produce;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataMongoTest
public class ProduceRepositoryTest {
    @Autowired
    private ProduceRepository produceRepository;

    @BeforeEach
    void setUp() {produceRepository.deleteAll();}

    @Test
    void saveAndFindProduce(){
        Produce cucumber = new Produce("Cucumber", LocalDate.parse("2027-02-25"),45,100);
        produceRepository.save(cucumber);
        Optional<Produce> findCucumber = produceRepository.findById(cucumber.getId());

        assertTrue(findCucumber.isPresent());

        Produce databaseProduce = findCucumber.get();
        assertEquals(cucumber.getId(), databaseProduce.getId());

    }

    @Test
    void testValidationRules(){
        Produce cucumber = new Produce(null, LocalDate.parse("2027-02-25"),45,100);

        assertThrows(DataIntegrityViolationException.class, () -> produceRepository.save(cucumber));
    }
}
