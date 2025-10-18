package exception;

public class RoomAlreadyReservedException extends RuntimeException {

    public RoomAlreadyReservedException(int roomNumber) {
        super("Комната №" + roomNumber + " уже забронирована!");
    }
}