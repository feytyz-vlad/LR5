package CarRentalSystem;

public class Client {
    // Приватні поля
    private String name;
    private String phone;
    private String licenseNumber;

    // Конструктор
    public Client(String name, String phone, String licenseNumber) {
        this.name = name;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
    }

    // Getter методи
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    // Setter методи
    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    // Метод для відображення інформації
    public void showInfo() {
        System.out.println("Клієнт: " + name + ", Телефон: " + phone +
                ", Посвідчення: " + licenseNumber);
    }
}