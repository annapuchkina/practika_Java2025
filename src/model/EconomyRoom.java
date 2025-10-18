package model;

public class EconomyRoom extends Room {
    public EconomyRoom(int number, int maxPeople, int pricePerNight) {
        super(number, maxPeople, pricePerNight);
    }

    public EconomyRoom(int number, int pricePerNight) {
        super(number, pricePerNight);
    }

    public EconomyRoom(int number, int maxPeople, Prices price) {
        super(number, maxPeople, price.getValue());
    }

    public EconomyRoom(int number, Prices price) {
        super(number, price.getValue());
    }
}
