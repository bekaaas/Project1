package repository;

import domain.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    void add(Client client);
    Optional<Client> findById(int id);
    Optional<Client> findByName(String name);
    List<Client> findAll();
}
