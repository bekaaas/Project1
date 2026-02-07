package repository;

import domain.Deal;

import java.util.List;
import java.util.Optional;

public interface DealRepository {
    void add(Deal deal);
    Optional<Deal> findById(int id);
    List<Deal> findAll();
    void update(Deal deal);
}
