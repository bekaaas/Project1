package service;

import domain.*;
import exception.EntityNotFoundException;
import exception.ValidationException;
import repository.PropertyRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PropertyService {
    private final PropertyRepository repo;

    public PropertyService(PropertyRepository repo) {
        this.repo = repo;
    }

    public void add(Property property) {
        validate(property);
        repo.add(property);
    }

    public Property getById(int id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Property not found: id=" + id));
    }

    public List<Property> getAll() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingInt(Property::getId))
                .collect(Collectors.toList());
    }

    public void updatePrice(int id, double newPrice) {
        if (newPrice <= 0) throw new ValidationException("Price must be > 0");
        Property p = getById(id);
        p.setPrice(newPrice);
        repo.update(p);
    }

    public void updateStatus(int id, PropertyStatus status) {
        Property p = getById(id);
        p.setStatus(status);
        if (status != PropertyStatus.RESERVED) p.setReservedClientId(null);
        repo.update(p);
    }

    public void delete(int id) {
        getById(id);
        repo.deleteById(id);
    }

    public void assignAgent(int propertyId, int agentId) {
        Property p = getById(propertyId);
        p.setResponsibleAgentId(agentId);
        repo.update(p);
    }

    public void reserve(int propertyId, int clientId) {
        Property p = getById(propertyId);
        if (p.getStatus() != PropertyStatus.ACTIVE) {
            throw new ValidationException("Property must be ACTIVE to reserve. Current status=" + p.getStatus());
        }
        p.setStatus(PropertyStatus.RESERVED);
        p.setReservedClientId(clientId);
        repo.update(p);
    }

    public void archive(int propertyId) {
        Property p = getById(propertyId);
        if (p.getStatus() != PropertyStatus.SOLD && p.getStatus() != PropertyStatus.RENTED) {
            throw new ValidationException("Only SOLD or RENTED properties can be archived");
        }
        p.setStatus(PropertyStatus.ARCHIVED);
        repo.update(p);
    }

    // Поиск по фильтрам (город/район/цена/комнаты)
    public List<Property> search(String city, String district,
                                 Double minPrice, Double maxPrice,
                                 Integer minRooms, Integer maxRooms) {
        return repo.findAll().stream()
                .filter(p -> p.getStatus() == PropertyStatus.ACTIVE || p.getStatus() == PropertyStatus.RESERVED)
                .filter(p -> city == null || city.isBlank() || p.getAddress().getCity().equalsIgnoreCase(city))
                .filter(p -> district == null || district.isBlank() || p.getAddress().getDistrict().equalsIgnoreCase(district))
                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                .filter(p -> minRooms == null || p.getRooms() >= minRooms)
                .filter(p -> maxRooms == null || p.getRooms() <= maxRooms)
                .sorted(Comparator.comparingInt(Property::getId))
                .collect(Collectors.toList());
    }

    private void validate(Property p) {
        if (p.getTitle() == null || p.getTitle().isBlank()) throw new ValidationException("Title is empty");
        if (p.getAddress() == null) throw new ValidationException("Address is null");
        if (p.getPrice() <= 0) throw new ValidationException("Price must be > 0");
        if (p.getArea() <= 0) throw new ValidationException("Area must be > 0");
        if (p.getRooms() < 0) throw new ValidationException("Rooms must be >= 0");
        if (p.getType() == null) throw new ValidationException("Type is null");
        if (p.getStatus() == null) throw new ValidationException("Status is null");
    }
}
