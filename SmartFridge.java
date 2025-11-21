package smart_home;

public class SmartFridge {
    private double temperature;
    private String productList;
    private int energyLevel;
    private boolean doorClosed;

    public SmartFridge(double temperature, String productList, int energyLevel, boolean doorClosed) {
        this.temperature = temperature;
        this.productList = productList;
        this.energyLevel = energyLevel;
        this.doorClosed = doorClosed;
    }

    public void setTemperature(double temp) {
        temperature = temp;
        System.out.println("Температуру холодильника встановлено на " + temperature + "°C");
    }

    public void addProduct(String product) {
        productList += (productList.isEmpty() ? "" : ", ") + product;
        System.out.println("Додано продукт: " + product);
    }

    public void removeProduct(String product) {
        productList = productList.replace(product, "").replaceAll(", ,", ",").replaceAll("^, |, $", "").trim();
        System.out.println("Видалено продукт: " + product);
    }

    public void openDoor() {
        doorClosed = false;
        System.out.println("Дверцята холодильника відкрито");
    }

    public void closeDoor() {
        doorClosed = true;
        System.out.println("Дверцята холодильника закрито");
    }

    public String getStatus() {
        return doorClosed ? "Закрито" : "Відкрито";
    }

    void runTest() {
        System.out.println("Тестування холодильника з продуктами: " + productList);
    }

    @Override
    public String toString() {
        return "Розумний холодильник{" +
                "температура=" + temperature +
                ", продукти='" + productList + '\'' +
                ", енергоспоживання=" + energyLevel +
                ", дверцята='" + getStatus() + '\'' +
                '}';
    }
}