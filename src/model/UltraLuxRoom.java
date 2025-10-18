package model;

public class UltraLuxRoom extends LuxRoom {
    public UltraLuxRoom(int number, int maxPeople, int pricePerNight) {
        super(number, maxPeople, pricePerNight);
    }

    public UltraLuxRoom(int number, int pricePerNight) {
        super(number, pricePerNight);
    }

    public UltraLuxRoom(int number, int maxPeople, Prices price) {
        super(number, maxPeople, price.getValue());
    }

    public UltraLuxRoom(int number, Prices price) {
        super(number, price.getValue());
    }

}
