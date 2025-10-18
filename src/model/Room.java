package model;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Room {
    private int number;
    private int maxPeople;
    private int pricePerNight;
    private boolean reserved;

    public Room (int number, int maxPeople, int pricePerNight, boolean reserved){
        this.number = number;
        this.maxPeople = maxPeople;
        this.pricePerNight = pricePerNight;
        this.reserved = reserved;
    }

    public Room(int number, int maxPeople, int pricePerNight) {
        this(number, maxPeople, pricePerNight, false);
    }

    public Room(int number, int pricePerNight) {
        this(number, ThreadLocalRandom.current().nextInt(1, 7), pricePerNight, false);
    }

    public int getNumber() {
        return number;
    }
    public int getMaxPeople() {
        return maxPeople;
    }
    public int getPricePerNight() {
        return pricePerNight;
    }
    public boolean isReserved() {
        return reserved;
    }

    public void setNumber(int number) {
        this.number = number;
    }
    public void setMaxPeople(int maxPeople) {
        this.maxPeople = maxPeople;
    }
    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }

    @Override
    public String toString() {
        return "Room{" +
                "number=" + number +
                ", maxPeople=" + maxPeople +
                ", pricePerNight=" + pricePerNight +
                ", reserved=" + reserved +
                '}';
    }
}
