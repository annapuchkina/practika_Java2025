package model;

public enum Prices {
    ECONOMY(3000),
    STANDARD(4500),
    LUX(9000),
    ULTRA_LUX(15000);

    private final int value;

    Prices(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
