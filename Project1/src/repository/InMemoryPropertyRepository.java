package repository;

import domain.Property;

import java.util.*;

public class InMemoryPropertyRepository implements PropertyRepository {
    private final Map<Integer, Property> storage = new HashMap<>();

    @Override
    public void add(Property property) {
        storage.put(property.getId(), property);
    }

    @Override
    public Optional<Property> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Property> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Property property) {
        storage.put(property.getId(), property);
    }

    @Override
    public void deleteById(int id) {
        storage.remove(id);
    }
}
