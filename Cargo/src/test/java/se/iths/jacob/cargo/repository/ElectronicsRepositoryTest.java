package se.iths.jacob.cargo.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.jacob.cargo.model.Electronics;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class ElectronicsRepositoryTest {
    @Autowired
    private ElectronicsRepository eR;

    @BeforeEach
    void setUp() {
        eR.deleteAll();
    }

    @Test
    @DisplayName("Saving to mongodb and checking")
    void savingAndChecking() {
        Electronics electronics = new Electronics("Tv", 7999.0, 5);
        eR.save(electronics);
        Optional<Electronics> query = eR.findById(electronics.getId());

        assertTrue(query.isPresent());
        assertEquals("Tv", query.get().getName());
        assertEquals(7999.0, query.get().getPrice());
        assertEquals(5, query.get().getQuantity());
    }

    @Test
    @DisplayName("Testing validation rule if working")
    void validationRuleCheck() {
        Electronics electronics = new Electronics(null, 100.0, 0);

        assertThrows(DataIntegrityViolationException.class, () -> eR.save(electronics));
    }


}