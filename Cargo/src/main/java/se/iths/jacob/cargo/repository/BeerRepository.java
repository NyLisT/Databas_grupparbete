package se.iths.jacob.cargo.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.jacob.cargo.model.Beer;


public interface BeerRepository extends MongoRepository<Beer, String> {
}