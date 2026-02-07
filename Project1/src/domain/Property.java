package domain;

import java.util.ArrayList;
import java.util.List;

public class Property {
    private final int id;

    private PropertyType type;
    private String title;
    private Address address;
    private double area;
    private int rooms;
    private double price;

    private PropertyStatus status;

    private Integer responsibleAgentId;
    private Integer reservedClientId;

    private final List<String> photos = new ArrayList<>();
    private final List<Integer> applicationIds = new ArrayList<>();

    public Property(int id, PropertyType type, String title, Address address,
                    double area, int rooms, double price) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.address = address;
        this.area = area;
        this.rooms = rooms;
        this.price = price;
        this.status = PropertyStatus.ACTIVE;
        this.responsibleAgentId = null;
        this.reservedClientId = null;
    }

    public int getId() { return id; }
    public PropertyType getType() { return type; }
    public String getTitle() { return title; }
    public Address getAddress() { return address; }
    public double getArea() { return area; }
    public int getRooms() { return rooms; }
    public double getPrice() { return price; }
    public PropertyStatus getStatus() { return status; }
    public Integer getResponsibleAgentId() { return responsibleAgentId; }
    public Integer getReservedClientId() { return reservedClientId; }
    public List<String> getPhotos() { return photos; }
    public List<Integer> getApplicationIds() { return applicationIds; }

    public void setType(PropertyType type) { this.type = type; }
    public void setTitle(String title) { this.title = title; }
    public void setAddress(Address address) { this.address = address; }
    public void setArea(double area) { this.area = area; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public void setPrice(double price) { this.price = price; }
    public void setStatus(PropertyStatus status) { this.status = status; }
    public void setResponsibleAgentId(Integer responsibleAgentId) { this.responsibleAgentId = responsibleAgentId; }
    public void setReservedClientId(Integer reservedClientId) { this.reservedClientId = reservedClientId; }

    public void addPhoto(String photoRef) { photos.add(photoRef); }
    public void addApplicationId(int applicationId) { applicationIds.add(applicationId); }

    @Override
    public String toString() {
        return "Property{id=" + id +
                ", type=" + type +
                ", title='" + title + '\'' +
                ", address=" + address +
                ", area=" + area +
                ", rooms=" + rooms +
                ", price=" + price +
                ", status=" + status +
                ", agentId=" + responsibleAgentId +
                ", reservedClientId=" + reservedClientId +
                '}';
    }
}
