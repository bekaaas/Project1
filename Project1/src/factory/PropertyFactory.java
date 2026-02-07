package factory;

import domain.Address;
import domain.Property;
import domain.PropertyType;

public class PropertyFactory {

    public Property create(int id,
                           PropertyType type,
                           String title,
                           Address address,
                           double area,
                           int rooms,
                           double price) {
        return new Property(id, type, title, address, area, rooms, price);
    }
}
