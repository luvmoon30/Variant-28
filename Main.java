import java.util.List;

public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();
        garage.add(new Car("А101АА", "Kia Rio", 2021, 45000, true));
        garage.add(new Car("В202ВВ", "Lada Vesta", 2024, 8000, false));
        garage.add(new Car("С303СС", "Kia Rio", 2020, 62000, true));
        garage.add(new Car("М404ММ", "Toyota Camry", 2025, 5000, true));
        garage.add(new Car("К505КК", "Lada Vesta", 2023, 21000, true));

        System.out.println("Все автомобили:");
        List<Car> copy = garage.getAll();
        copy.forEach(System.out::println);
        copy.clear();
        System.out.println("После очистки копии в гараже: " + garage.getAll().size());

        System.out.println("Поиск А101АА: " + garage.findByPlate("А101АА"));
        System.out.println("Свободные после 2020 года по возрастанию пробега: "
                + garage.availablePlatesNewerThan(2020));

        System.out.println("Группировка по модели:");
        garage.groupByModel().forEach((model, cars) ->
                System.out.println(model + ": " + cars));

        try {
            new Car("Е606ЕЕ", "Kia Rio", 1989, 100000, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания: " + e.getMessage());
        }

        try {
            garage.add(new Car("А101АА", "Toyota Camry", 2022, 30000, false));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }

        System.out.println("Удаление А101АА: " + garage.remove("А101АА"));
        System.out.println("Повторное удаление: " + garage.remove("А101АА"));
        System.out.println("Поиск после удаления: " + garage.findByPlate("А101АА"));
    }
}

