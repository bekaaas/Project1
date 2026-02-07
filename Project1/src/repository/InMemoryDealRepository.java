package repository;

import domain.Deal;

import java.util.*;

public class InMemoryDealRepository implements DealRepository {
    private final Map<Integer, Deal> storage = new HashMap<>();

    @Override
    public void add(Deal deal) {
        storage.put(deal.getId(), deal);
    }

    @Override
    public Optional<Deal> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Deal> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Deal deal) {
        storage.put(deal.getId(), deal);
    }
}
