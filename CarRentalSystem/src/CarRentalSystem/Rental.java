package CarRentalSystem;

import java.time.LocalDate;

public class Rental {
    // Приватні поля
    private Client client;
    private Car car;
    private LocalDate startDate;
    private LocalDate endDate;
    private int days;
    private double totalPrice;

    // Конструктор
    public Rental(Client client, Car car, int days) {
        this.client = client;
        this.car = car;
        this.days = days;
        this.startDate = LocalDate.now();
        this.endDate = startDate.plusDays(days);
        this.totalPrice = car.getPrice(days);
        car.setAvailable(false);
    }

    // Getter методи
    public Client getClient() {
        return client;
    }

    public Car getCar() {
        return car;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getDays() {
        return days;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    // Setter методи
    public void setClient(Client client) {
        this.client = client;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public void setDays(int days) {
        this.days = days;
        this.endDate = startDate.plusDays(days);
        this.totalPrice = car.getPrice(days);
    }

    // Метод завершення оренди
    public void completeRental() {
        car.setAvailable(true);
        System.out.println("Оренда завершена для: " + client.getName());
    }

    // Метод для відображення інформації про оренду
    public void showRentalInfo() {
        System.out.println("\n--- Інформація про оренду ---");
        client.showInfo();
        car.showInfo();
        System.out.println("Період: " + startDate + " до " + endDate +
                " (" + days + " днів)");
        System.out.println("Загальна вартість: " + totalPrice + " грн");
        System.out.println("----------------------------");
    }
}