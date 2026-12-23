package se.iths.jacob.cargo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.jacob.cargo.model.Electronics;

public interface ElectronicsRepository extends MongoRepository<Electronics, String> {
}