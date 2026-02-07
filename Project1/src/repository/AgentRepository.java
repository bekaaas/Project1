package repository;

import domain.Agent;

import java.util.List;
import java.util.Optional;

public interface AgentRepository {
    void add(Agent agent);
    Optional<Agent> findById(int id);
    Optional<Agent> findByName(String name);
    List<Agent> findAll();
}
