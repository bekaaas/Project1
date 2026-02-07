package repository;

import domain.Agent;

import java.util.*;

public class InMemoryAgentRepository implements AgentRepository {
    private final Map<Integer, Agent> storage = new HashMap<>();

    @Override
    public void add(Agent agent) {
        storage.put(agent.getId(), agent);
    }

    @Override
    public Optional<Agent> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Agent> findByName(String name) {
        return storage.values().stream()
                .filter(a -> a.getFullName().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public List<Agent> findAll() {
        return new ArrayList<>(storage.values());
    }
}
