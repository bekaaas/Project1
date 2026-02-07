package service;

import domain.Client;
import exception.ValidationException;

import java.util.List;

public class FavoriteService {

    public void addToFavorites(Client client, int propertyId) {
        if (client == null) throw new ValidationException("Client is null");
        client.addFavorite(propertyId);
    }

    public void removeFromFavorites(Client client, int propertyId) {
        if (client == null) throw new ValidationException("Client is null");
        client.removeFavorite(propertyId);
    }

    public List<Integer> getFavorites(Client client) {
        if (client == null) throw new ValidationException("Client is null");
        return client.getFavoritePropertyIds();
    }
}
