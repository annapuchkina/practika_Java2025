package model;

public abstract class ProRoom extends Room {
    public ProRoom(int number, int maxPeople, int pricePerNight) {
        super(number, maxPeople, pricePerNight);
    }

    public ProRoom(int number, int pricePerNight) {
        super(number, pricePerNight);
    }
}
