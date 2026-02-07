package repository;

import domain.Application;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository {
    void add(Application application);
    Optional<Application> findById(int id);
    List<Application> findAll();
    void update(Application application);
}
