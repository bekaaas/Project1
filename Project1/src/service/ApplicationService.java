package service;

import domain.*;
import exception.EntityNotFoundException;
import exception.ValidationException;
import repository.ApplicationRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ApplicationService {
    private final ApplicationRepository repo;
    private int seq = 1;

    public ApplicationService(ApplicationRepository repo) {
        this.repo = repo;
    }

    public Application create(int propertyId, int clientId, ApplicationType type) {
        if (type == null) throw new ValidationException("Application type is null");
        Application app = new Application(seq++, propertyId, clientId, type);
        repo.add(app);
        return app;
    }

    public Application getById(int id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Application not found: id=" + id));
    }

    public List<Application> getAll() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingInt(Application::getId))
                .collect(Collectors.toList());
    }

    public void approve(int appId) {
        Application app = getById(appId);
        if (app.getStatus() != ApplicationStatus.NEW) throw new ValidationException("Only NEW applications can be approved");
        app.setStatus(ApplicationStatus.APPROVED);
        repo.update(app);
    }

    public void reject(int appId) {
        Application app = getById(appId);
        if (app.getStatus() != ApplicationStatus.NEW) throw new ValidationException("Only NEW applications can be rejected");
        app.setStatus(ApplicationStatus.REJECTED);
        repo.update(app);
    }
}
