package service;

import domain.Client;
import exception.EntityNotFoundException;
import exception.ValidationException;
import repository.ClientRepository;

import java.util.List;

public class ClientService {
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public Client getOrCreateByName(String name) {
        return repo.findByName(name).orElseGet(() -> {
            int newId = nextId();
            Client c = new Client(newId, name, "N/A");
            repo.add(c);
            return c;
        });
    }

    public Client getById(int id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Client not found: id=" + id));
    }

    public List<Client> getAll() { return repo.findAll(); }

    private int nextId() {
        return repo.findAll().stream().mapToInt(Client::getId).max().orElse(0) + 1;
    }

    public void validateName(String name) {
        if (name == null || name.isBlank()) throw new ValidationException("Name is empty");
    }
}
