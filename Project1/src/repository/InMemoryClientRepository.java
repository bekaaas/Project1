package repository;

import domain.Client;

import java.util.*;

public class InMemoryClientRepository implements ClientRepository {
    private final Map<Integer, Client> storage = new HashMap<>();

    @Override
    public void add(Client client) {
        storage.put(client.getId(), client);
    }

    @Override
    public Optional<Client> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Client> findByName(String name) {
        return storage.values().stream()
                .filter(c -> c.getFullName().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(storage.values());
    }
}
