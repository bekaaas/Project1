package repository;

import domain.Application;

import java.util.*;

public class InMemoryApplicationRepository implements ApplicationRepository {
    private final Map<Integer, Application> storage = new HashMap<>();

    @Override
    public void add(Application application) {
        storage.put(application.getId(), application);
    }

    @Override
    public Optional<Application> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Application> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Application application) {
        storage.put(application.getId(), application);
    }
}
