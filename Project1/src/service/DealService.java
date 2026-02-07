package service;

import domain.*;
import exception.ValidationException;
import repository.DealRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DealService {
    private final DealRepository repo;
    private final PropertyService propertyService;

    private int seq = 1;

    public DealService(DealRepository repo, PropertyService propertyService) {
        this.repo = repo;
        this.propertyService = propertyService;
    }






    public Deal completeDeal(int propertyId, Client client, Agent agent, DealType type, double finalPrice) {
        if (finalPrice <= 0) throw new ValidationException("Final price must be > 0");
        if (type == null) throw new ValidationException("Deal type is null");

        Property p = propertyService.getById(propertyId);

        boolean allowed =
                p.getStatus() == PropertyStatus.ACTIVE ||
                        (p.getStatus() == PropertyStatus.RESERVED && p.getReservedClientId() != null && p.getReservedClientId() == client.getId());

        if (!allowed) {
            throw new ValidationException("Property is not available for deal. Status=" + p.getStatus() + ", reservedClientId=" + p.getReservedClientId());
        }


        client.withdraw(finalPrice);


        agent.deposit(finalPrice);


        if (type == DealType.BUY) {
            propertyService.updateStatus(propertyId, PropertyStatus.SOLD);
        } else {
            propertyService.updateStatus(propertyId, PropertyStatus.RENTED);
        }

        Deal deal = new Deal(seq++, propertyId, client.getId(), agent.getId(), type, finalPrice);
        deal.setStatus(DealStatus.COMPLETED);

        repo.add(deal);

        client.addDeal(deal.getId());
        agent.addDeal(deal.getId());

        return deal;
    }

    public List<Deal> getAll() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingInt(Deal::getId))
                .collect(Collectors.toList());
    }
}
