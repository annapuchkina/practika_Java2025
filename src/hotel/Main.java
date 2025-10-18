package hotel;

import model.*;
import service.*;
import exception.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("\nПРОВЕРИМ БАЗОВЫЕ МЕТОДЫ\n" +
                "Каждый номер мы постараемся убрать, забронировать, \n" +
                "попробовать забронировать еще раз (ожидается ошибка), освободить и еще раз забронировать\n ");

        System.out.println("- ECONOMY ROOM");
        BasicRoomService<EconomyRoom> ecoService = new BasicRoomService<>();
        EconomyRoom eco = new EconomyRoom(101, Prices.ECONOMY);
        System.out.println("Создана комната: " + eco);

        ecoService.clean(eco);
        ecoService.reserve(eco);

        try {
            ecoService.reserve(eco);
        } catch (RoomAlreadyReservedException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        ecoService.free(eco);
        ecoService.reserve(eco);
        System.out.println();


        System.out.println("- STANDARD ROOM");
        BasicRoomService<StandardRoom> stdService = new BasicRoomService<>();
        StandardRoom std = new StandardRoom(202, Prices.STANDARD);
        System.out.println("Создана комната: " + std);

        stdService.clean(std);
        stdService.reserve(std);

        try {
            stdService.reserve(std);
        } catch (RoomAlreadyReservedException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        stdService.free(std);
        stdService.reserve(std);
        System.out.println();


        System.out.println("- LUX ROOM");
        PremiumRoomService<LuxRoom> luxService = new PremiumRoomService<>();
        LuxRoom lux = new LuxRoom(303, 3, Prices.LUX);
        System.out.println("Создана комната: " + lux);

        luxService.clean(lux);
        luxService.reserve(lux);

        try {
            luxService.reserve(lux);
        } catch (RoomAlreadyReservedException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        luxService.free(lux);
        luxService.reserve(lux);
        System.out.println("\nПРОВЕРИМ ДОСТАВКУ В ЛЮКСОВОМ НОМЕРЕ");
        luxService.foodDelivery(lux, "пицца");
        luxService.free(lux);
        luxService.foodDelivery(lux, "пицца");
        System.out.println();


        System.out.println("- ULTRA ROOM");
        PremiumRoomService<UltraLuxRoom> ultraService = new PremiumRoomService<>();
        UltraLuxRoom ultra = new UltraLuxRoom(404, Prices.ULTRA_LUX);
        System.out.println("Создана комната: " + ultra);

        ultraService.clean(ultra);
        ultraService.reserve(ultra);

        try {
            ultraService.reserve(ultra);
        } catch (RoomAlreadyReservedException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        ultraService.foodDelivery(ultra, "салат");
        ultraService.free(ultra);
        ultraService.foodDelivery(ultra, "салат");
        ultraService.reserve(ultra);
        System.out.println();


        System.out.println("ПРОВЕРКА ДЖЕНЕРИК ROOMSERVICE");
        BasicRoomService<ProRoom> proService = new BasicRoomService<>();
        System.out.println("- StandardRoom наследует ProRoom");
        proService.free(std);
        proService.reserve(std);
        System.out.println();

        System.out.println("- LuxRoom наследует ProRoom");
        proService.free(lux);
        proService.reserve(lux);
        System.out.println();

        System.out.println("- UltraLuxRoom наследует ProRoom");
        proService.free(ultra);
        proService.reserve(ultra);
        System.out.println();
    }
}