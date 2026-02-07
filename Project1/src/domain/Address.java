package domain;

public class Address {
    private String city;
    private String district; // район
    private String street;
    private String house;

    public Address(String city, String district, String street, String house) {
        this.city = city;
        this.district = district;
        this.street = street;
        this.house = house;
    }

    public String getCity() { return city; }
    public String getDistrict() { return district; }
    public String getStreet() { return street; }
    public String getHouse() { return house; }

    public void setCity(String city) { this.city = city; }
    public void setDistrict(String district) { this.district = district; }
    public void setStreet(String street) { this.street = street; }
    public void setHouse(String house) { this.house = house; }

    @Override
    public String toString() {
        return city + ", " + district + ", " + street + " " + house;
    }
}
