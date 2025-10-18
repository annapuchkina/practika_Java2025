package service;

import exception.RoomAlreadyReservedException;
import model.Room;

public class BasicRoomService<T extends Room> implements RoomService<T> {

    @Override
    public void clean(T room) {
        System.out.println("Уборка комнаты №" + room.getNumber());
    }

    @Override
    public void reserve(T room) {
        if (!room.isReserved()) {
            room.setReserved(true);
            System.out.println("Бронирование комнаты №" + room.getNumber());
        } else {
            throw new RoomAlreadyReservedException(room.getNumber());
        }
    }

    @Override
    public void free(T room) {
        if (room.isReserved()) {
            room.setReserved(false);
            System.out.println("Теперь комната №" + room.getNumber() + " свободна");
        } else {
            System.out.println("Комната №" + room.getNumber() + " уже свободна");
        }
    }
}