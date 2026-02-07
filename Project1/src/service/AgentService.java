package service;

import domain.Agent;
import exception.EntityNotFoundException;
import exception.ValidationException;
import repository.AgentRepository;

import java.util.List;

public class AgentService {
    private final AgentRepository repo;

    public AgentService(AgentRepository repo) {
        this.repo = repo;
    }

    public Agent getOrCreateByName(String name) {
        validateName(name);

        return repo.findByName(name).orElseGet(() -> {
            int newId = nextId();
            Agent a = new Agent(newId, name, "N/A");
            repo.add(a);
            return a;
        });
    }

    public Agent getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agent not found: id=" + id));
    }

    public List<Agent> getAll() {
        return repo.findAll();
    }

    private int nextId() {
        return repo.findAll().stream().mapToInt(Agent::getId).max().orElse(0) + 1;
    }

    public void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new ValidationException("Name is empty");
        }
    }
}
