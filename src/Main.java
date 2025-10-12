import java.util.*;
import java.util.stream.*;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.printf("%n№ 2.1 Массивы (Работа с парком машин)%n");
        Random random = new Random();
        int currentYear = 2025;

        int[] carYears = new int[50];
        for (int i = 0; i < carYears.length; i++) {
            carYears[i] = 2000 + random.nextInt(26);
        }

        System.out.println("Машины, выпущенные после 2015 года:");
        for (int i = 0; i < carYears.length; i++) {
            if (carYears[i] > 2015) {
                System.out.println("Машина №" + (i + 1) + ": год выпуска " + carYears[i]);
            }
        }

        int sumAges = 0;
        for (int year : carYears) {
            sumAges += currentYear - year;
        }

        double avgAge = (double) sumAges / carYears.length;
        System.out.printf("%nСредний возраст машин: %.2f лет%n", avgAge);


        System.out.printf("%n№2.2 Коллекции (Управление моделями)%n");
        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry",
                "BMW X5",
                "Tesla",
                "Lada Granta",
                "Lada Vesta",
                "Renault Logan",
                "Kia Rio",
                "Hyundai Solaris",
                "Volkswagen Polo",
                "Lada Kalina",
                "Kia Rio"
                ));

        System.out.println("Изначальный список моделей машин:");
        System.out.println(models);

        for (int i = 0; i < models.size(); i++) {
            if (models.get(i).toLowerCase().contains("tesla")) {
                models.set(i, "ELECTRO_CAR");
            }
        }

        Set<String> modelsWithoutDuplicates = new HashSet<>(models);

        List<String> sortedModels = new ArrayList<>(modelsWithoutDuplicates);
        sortedModels.sort(Comparator.reverseOrder());

        System.out.println("\nСписок моделей машин без дубликатов и в обратном алфавитном порядке:");
        System.out.println(sortedModels);

        Set<String> finalSet = new TreeSet<>(Comparator.reverseOrder());
        finalSet.addAll(sortedModels);

        System.out.println("\nИтоговый Set:");
        System.out.println(finalSet);


        System.out.printf("%n№2.3 Equals/hashCode (Сравнение автомобилей)%n");

        Car car1 = new Car("1HGCM82633A004352", "Granta", "Lada", 2020, 30000, 850000, CarType.SEDAN);
        Car car2 = new Car("XTA219110L1234567", "Vesta", "Lada", 2022, 20000, 950000, CarType.SEDAN);
        Car car3 = new Car("WVWZZZ1JZXW000321", "Solaris", "Hyundai", 2021, 25000, 1100000, CarType.SEDAN );
        Car car4 = new Car("1HGCM82633A004352", "Logan", "Renault", 2023, 10000, 990000, CarType.SEDAN);

        Set<Car> cars1 = new HashSet<>();
        cars1.add(car1);
        cars1.add(car2);
        cars1.add(car3);
        cars1.add(car4);

        System.out.println("\nМашины в хешсет (количество должно быть = 3, так как car1 и car4 имеют одинаковый vin):");
        for (Car car : cars1) {
            System.out.println(car);
        }

        List<Car> sortedCars = new ArrayList<>(cars1);
        Collections.sort(sortedCars);

        System.out.println("\nСписок машин после сортировки по году выпуска (от новых к старым):");
        for (Car car : sortedCars) {
            System.out.println(car);
        }


        System.out.printf("%n№2.4 Stream API (Анализ автопарка)%n");

        List<Car> cars2 = List.of(
                new Car("1HGCM82633A004352", "Granta",  "Lada",    2020,  30000,  850000, CarType.SEDAN),
                new Car("XTA219110L1234567","Vesta",   "Lada",    2022,  20000,  950000, CarType.SEDAN),
                new Car("WVWZZZ1JZXW000321","Solaris", "Hyundai", 2021,  48000, 1100000, CarType.SEDAN),
                new Car("JN1CV6EK9HM450789","Rio",     "Kia",     2019,  52000,  900000, CarType.SEDAN),
                new Car("WAUZZZ8K9CA123456","Polo",    "VW",      2018, 120000,  700000, CarType.SEDAN),
                new Car("VF1LSR40961234567","Logan",   "Renault", 2023,  10000,  980000, CarType.SEDAN),
                new Car("3N1AB7AP4GL123456","Almera",  "Nissan",  2017,  45000,  650000, CarType.SEDAN),
                new Car("L6T12345678901234","Rapid",   "Skoda",   2020,  15000,  990000, CarType.SEDAN)
        );

        List<Car> mileageLess50k  = cars2.stream()
                .filter(c -> c.getMileage() < 50000)
                .toList();

        System.out.println("\nМашины с пробегом < 50 000 км:");
        mileageLess50k.forEach(System.out::println);

        List<Car> sortByPriceDesc = cars2.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .toList();

        System.out.println("\nВсе машины по цене (по убыванию):");
        sortByPriceDesc.forEach(System.out::println);

        System.out.println("\nТоп-3 самых дорогих машины:");
        sortByPriceDesc.stream().limit(3).forEach(System.out::println);

        double avgMileage = cars2.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0.0);

        System.out.printf("%nСредний пробег всех машин: %.2f км%n", avgMileage);

        Map<String, List<Car>> byManufacturer = cars2.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));

        System.out.println("\nГруппировка по производителю:");
        byManufacturer.forEach((manufacturer, list) -> {
            System.out.println("- " + manufacturer + " (кол-во: " + list.size() + ")");
            list.forEach(c -> System.out.println("\t" + c));
        });



        System.out.printf("%nДоп. задание по всем темам*%n");

        CarDealership dealer = new CarDealership();

        dealer.addCar(new Car("111","Granta","Lada",   2020, 30000, 850000,  CarType.SEDAN));
        dealer.addCar(new Car("222","Vesta", "Lada",   2022, 20000, 950000,  CarType.SEDAN));
        dealer.addCar(new Car("333","Solaris","Hyundai",2021,48000,1100000,CarType.SEDAN));
        dealer.addCar(new Car("444","Rio",   "Kia",    2019, 52000, 900000,  CarType.SEDAN));
        dealer.addCar(new Car("555","Tiguan","VW",     2018,120000,1450000,CarType.SUV));
        dealer.addCar(new Car("666","Model 3","Tesla", 2023, 15000, 3200000,CarType.ELECTRIC));

        int choice;
        do {
            printMenu();
            choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> addCar(dealer);
                case 2 -> findByManufacturer(dealer);
                case 3 -> averagePriceByType(dealer);
                case 4 -> sortedByYear(dealer);
                case 5 -> showStatistics(dealer);
                case 6 -> showAll(dealer);
                case 0 -> System.out.println("Выход");
                default -> System.out.println("Неверный пункт меню");
            }
        } while (choice != 0);
    }

    private static void printMenu() {
        System.out.println("\nВыберите, какой метод хотите вызвать:");
        System.out.println("1. Добавить машину в автоцентр (проверять дубликаты по VIN)");
        System.out.println("2. Найти все машины указанного производителя (использовать Stream)");
        System.out.println("3. Вывести среднюю цену машин определённого типа (SUV, ELECTRIC и др.)");
        System.out.println("4. Вернуть список машин, отсортированных по году выпуска (от новых к старым)");
        System.out.println("5. Статистика (количество машин каждого типа, самая старая и самая новая машина в наличии)");
        System.out.println("6. Показать все машины");
        System.out.println("0. Выход");
    }

    private static void addCar(CarDealership dealer) {
        String vin  = readLine("VIN: ");
        String model = readLine("Модель: ");
        String maker = readLine("Производитель: ");
        int year = readYear("Год выпуска: ");
        int mileage = readInt("Пробег: ");
        double price = readDouble("Цена: ");
        CarType type = chooseCarType();

        Car car = new Car(vin, model, maker, year, mileage, price, type);
        if (dealer.addCar(car)) {
            System.out.println("Машина c vin " + vin + " добавлена!");
        } else {
            System.out.println("Машина с таким vin уже есть!");
        }
    }

    private static void findByManufacturer(CarDealership dealer) {
        String manufacturer = readLine("Производитель: ");
        var list = dealer.findByManufacturer(manufacturer);
        if (list.isEmpty()) System.out.println("Нет машин производителя " + manufacturer);
        else list.forEach(System.out::println);
    }

    private static void averagePriceByType(CarDealership dealer) {
        CarType type = chooseCarType();
        var avg = dealer.averagePriceByType(type);
        System.out.println(avg.isPresent()
                ? "Средняя цена для " + type + ": " + String.format("%.2f", avg.getAsDouble())
                : "Нет машин типа " + type);
    }

    private static void sortedByYear(CarDealership dealer) {
        dealer.sortedByYearDesc().forEach(System.out::println);
    }

    private static void showStatistics(CarDealership dealer) {
        System.out.println("Количество по типам: " + dealer.countByType());
        System.out.println("Самая старая: " + dealer.oldestCar().orElse(null));
        System.out.println("Самая новая: " + dealer.newestCar().orElse(null));
    }

    private static void showAll(CarDealership dealer) {
        dealer.getAll().forEach(System.out::println);
    }

    private static CarType chooseCarType() {
        System.out.println("\nВыберите тип машины:");
        CarType[] types = CarType.values();

        for (int i = 0; i < types.length; i++) {
            System.out.printf("%d - %s%n", i + 1, types[i]);
        }

        while (true) {
            int choice = readInt("Ваш выбор: ");
            if (choice >= 1 && choice <= types.length) {
                return types[choice - 1];
            }
            System.out.println("Некорректное значение! Введите число от 1 до " + types.length);
        }
    }

    private static int readYear(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int year = Integer.parseInt(SC.nextLine().trim());
                if (year >= 1900 && year <= 2025) {
                    return year;
                }
                System.out.println("Год выпуска должен быть >1900 и <2025!");
            } catch (NumberFormatException e) {
                System.out.println("Введите корректное целое число!");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(SC.nextLine().trim());
                if (val >= 0)
                    return val;
            } catch (Exception e) {
                System.out.println("Введите целое положительное число!");
            }
        }
    }
    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = Double.parseDouble(SC.nextLine().trim().replace(",", "."));
                return val;
            } catch (Exception e) {
                System.out.println("Введите число!");
            }
        }
    }
}

