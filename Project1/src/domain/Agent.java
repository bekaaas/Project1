package domain;

import java.util.ArrayList;
import java.util.List;

public class Agent extends Person {

    private final List<Integer> assignedPropertyIds = new ArrayList<>();
    private final List<Integer> dealIds = new ArrayList<>();

    public Agent(int id, String fullName, String phone) {
        super(id, fullName, phone);
    }

    public List<Integer> getAssignedPropertyIds() { return assignedPropertyIds; }
    public List<Integer> getDealIds() { return dealIds; }

    public void assignProperty(int propertyId) {
        if (!assignedPropertyIds.contains(propertyId)) assignedPropertyIds.add(propertyId);
    }

    public void addDeal(int dealId) {
        dealIds.add(dealId);
    }
}
