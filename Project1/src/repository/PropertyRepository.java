package repository;

import domain.Property;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository {
    void add(Property property);
    Optional<Property> findById(int id);
    List<Property> findAll();
    void update(Property property);
    void deleteById(int id);
}
