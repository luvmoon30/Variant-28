import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Garage {
    private final Map<String, Car> cars = new LinkedHashMap<>();

    public void add(Car x) {
        if (cars.containsKey(x.getPlate())) {
            throw new IllegalArgumentException("Госномер уже существует: " + x.getPlate());
        }
        cars.put(x.getPlate(), x);
    }

    public Optional<Car> findByPlate(String plate) {
        return Optional.ofNullable(cars.get(plate));
    }

    public boolean remove(String plate) {
        return cars.remove(plate) != null;
    }

    public List<Car> getAll() {
        return new ArrayList<>(cars.values());
    }

    public List<String> availablePlatesNewerThan(int year) {
        return cars.values().stream()
                .filter(Car::isAvailable)
                .filter(car -> car.getYear() > year)
                .sorted(Comparator.comparingInt(Car::getMileageKm))
                .map(Car::getPlate)
                .collect(Collectors.toList());
    }

    public Map<String, List<Car>> groupByModel() {
        return cars.values().stream()
                .collect(Collectors.groupingBy(Car::getModel));
    }
}

