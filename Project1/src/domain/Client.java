package domain;

import java.util.ArrayList;
import java.util.List;

public class Client extends Person {
    private final List<Integer> favoritePropertyIds = new ArrayList<>();
    private final List<Integer> applicationIds = new ArrayList<>();
    private final List<Integer> dealIds = new ArrayList<>();

    public Client(int id, String fullName, String phone) {
        super(id, fullName, phone);
    }

    public List<Integer> getFavoritePropertyIds() { return favoritePropertyIds; }
    public List<Integer> getApplicationIds() { return applicationIds; }
    public List<Integer> getDealIds() { return dealIds; }

    public void addFavorite(int propertyId) {
        if (!favoritePropertyIds.contains(propertyId)) favoritePropertyIds.add(propertyId);
    }

    public void removeFavorite(int propertyId) {
        favoritePropertyIds.remove((Integer) propertyId);
    }

    public void addApplication(int applicationId) {
        applicationIds.add(applicationId);
    }

    public void addDeal(int dealId) {
        dealIds.add(dealId);
    }
}
