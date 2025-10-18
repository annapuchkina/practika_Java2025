package model;

public class LuxRoom extends ProRoom {
    public LuxRoom(int number, int maxPeople, int pricePerNight) {
        super(number, maxPeople, pricePerNight);
    }

    public LuxRoom(int number, int pricePerNight) {
        super(number, pricePerNight);
    }

    public LuxRoom(int number, int maxPeople, Prices price) {
        super(number, maxPeople, price.getValue());
    }

    public LuxRoom(int number, Prices price) {
        super(number, price.getValue());
    }

}
