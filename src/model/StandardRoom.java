package model;

public class StandardRoom extends ProRoom {
    public StandardRoom(int number, int maxPeople, int pricePerNight) {
        super(number, maxPeople, pricePerNight);
    }

    public StandardRoom(int number, int pricePerNight) {
        super(number, pricePerNight);
    }

    public StandardRoom(int number, int maxPeople, Prices price) {
        super(number, maxPeople, price.getValue());
    }

    public StandardRoom(int number, Prices price) {
        super(number, price.getValue());
    }

}
