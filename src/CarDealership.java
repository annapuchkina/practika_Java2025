import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {
    private final List<Car> cars = new ArrayList<>();
    private final Set<String> vins = new HashSet<>();

    public boolean addCar(Car car) {
        if (!vins.add(car.getVin())) {
            return false;
        }
        cars.add(car);
        return true;
    }

    public List<Car> getAll() { return List.copyOf(cars); }

    public List<Car> findByManufacturer(String manufacturer) {
        return cars.stream()
                .filter(c -> c.getManufacturer().equalsIgnoreCase(manufacturer))
                .toList();
    }

    public OptionalDouble averagePriceByType(CarType type) {
        return cars.stream()
                .filter(c -> c.getType() == type)
                .mapToDouble(Car::getPrice)
                .average();
    }

    public List<Car> sortedByYearDesc() {
        return cars.stream()
                .sorted()
                .toList();
    }

    public Map<CarType, Long> countByType() {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }

    public Optional<Car> oldestCar() {
        return cars.stream()
                .min(Comparator.comparingInt(Car::getYear));
    }

    public Optional<Car> newestCar() {
        return cars.stream()
                .max(Comparator.comparingInt(Car::getYear));
    }
}
