package service;

import exception.RoomAlreadyReservedException;
import model.LuxRoom;

public class PremiumRoomService<T extends LuxRoom> implements LuxRoomService<T> {

    @Override
    public void clean(T room) {
        System.out.println("Уборка премиум комнаты №" + room.getNumber());
    }

    @Override
    public void reserve(T room) {
        if (room.isReserved()) {
            throw new RoomAlreadyReservedException(room.getNumber());
        }
        room.setReserved(true);
        System.out.println("Бронирование премиум комнаты №" + room.getNumber());
    }

    @Override
    public void free(T room) {
        if (room.isReserved()) {
            room.setReserved(false);
            System.out.println("Теперь премиум комната №" + room.getNumber() + " свободна");
        } else {
            System.out.println("Премиум комната №" + room.getNumber() + " уже свободна");
        }
    }

    @Override
    public void foodDelivery(T room, String order) {
        if (!room.isReserved()) {
            System.out.println("Нельзя заказать доставку еды в комнату №" + room.getNumber());
            return;
        }
        System.out.println("Доставка '" + order + "' в комнату №" + room.getNumber());
    }
}
