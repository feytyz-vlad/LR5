package CarRentalSystem;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Створення автомобілів
        List<Car> cars = new ArrayList<>();

        cars.add(new EconomyCar("Renault", "Logan", 600));
        cars.add(new EconomyCar("Hyundai", "Accent", 650));
        cars.add(new EconomyCar("Skoda", "Rapid", 700));

        cars.add(new ComfortCar("Toyota", "Corolla", 1000));
        cars.add(new ComfortCar("Volkswagen", "Passat", 1100));

        cars.add(new PremiumCar("BMW", "5-Series", 2000));
        cars.add(new PremiumCar("Mercedes", "E-Class", 2200));
        cars.add(new PremiumCar("Audi", "A6", 2100));

        System.out.println("=== СИСТЕМА ПРОКАТУ АВТОМОБІЛІВ ===\n");
        System.out.println("Список автомобілів для прокату:\n");
        for (Car car : cars) {
            car.showInfo();
        }

        // Створення клієнтів (об'єкти класу Client)
        Client client1 = new Client("Іван Петренко", "+380501234567", "ВО123456");
        Client client2 = new Client("Марія Коваленко", "+380671234567", "СН987654");
        Client client3 = new Client("Олег Шевченко", "+380931234567", "АХ456789");

        System.out.println("\n\nСписок клієнтів:\n");
        client1.showInfo();
        client2.showInfo();
        client3.showInfo();

        // Створення орend (об'єкти класу Rental - асоціація)
        System.out.println("\n\n=== СТВОРЕННЯ ОРЕНД ===");

        Rental rental1 = new Rental(client1, cars.get(0), 3);
        rental1.showRentalInfo();

        Rental rental2 = new Rental(client2, cars.get(5), 7);
        rental2.showRentalInfo();

        Rental rental3 = new Rental(client3, cars.get(3), 5);
        rental3.showRentalInfo();

        // Показати оновлений список автомобілів
        System.out.println("\n\nОновлений список автомобілів:\n");
        for (Car car : cars) {
            car.showInfo();
        }

        // Демонстрація використання getter/setter
        System.out.println("\n\n=== ДЕМОНСТРАЦІЯ GETTER/SETTER ===");
        System.out.println("Старе ім'я клієнта: " + client1.getName());
        client1.setName("Іван Петрович Петренко");
        System.out.println("Нове ім'я клієнта: " + client1.getName());

        System.out.println("\nСтара ціна автомобіля: " + cars.get(0).getPricePerDay() + " грн");
        cars.get(0).setPricePerDay(550);
        System.out.println("Нова ціна автомобіля: " + cars.get(0).getPricePerDay() + " грн");

        // Завершення оренди
        System.out.println("\n\n=== ЗАВЕРШЕННЯ ОРЕНДИ ===");
        rental1.completeRental();
        rental2.completeRental();

        System.out.println("\nФінальний список автомобілів:\n");
        for (Car car : cars) {
            car.showInfo();
        }
    }
}