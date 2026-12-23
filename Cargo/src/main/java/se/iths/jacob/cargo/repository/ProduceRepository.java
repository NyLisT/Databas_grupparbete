package se.iths.jacob.cargo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.jacob.cargo.model.Produce;

public interface ProduceRepository extends MongoRepository<Produce, String> {
    //Springframework CRUD magic
}
