package smart_home;

public class Thermostat extends Sensor {
    private double setTemperature;
    private String mode;
    private double currentTemperature;

    public Thermostat(double setTemperature, String mode, double currentTemperature, boolean active) {
        super("Термостат", active);
        this.setTemperature = setTemperature;
        this.mode = mode;
        this.currentTemperature = currentTemperature;
    }

    @Override
    public void calibrate() {
        System.out.println("Калібрування Thermostat в режимі '" + mode + "'");
    }

    public void changeMode(String newMode) {
        mode = newMode;
        System.out.println("Режим Thermostat змінено на '" + mode + "'");
    }

    public void setTemperature(double temp) {
        setTemperature = temp;
        System.out.println("Встановлено температуру: " + temp + "°C");
    }

    public void updateCurrentTemperature(double temp) {
        currentTemperature = temp;
        System.out.println("Оновлено поточну температуру: " + temp + "°C");
    }

    @Override
    public void runTest() {
        System.out.println("Тест Thermostat: режим '" + mode +
                "', поточна t°=" + currentTemperature);
    }

    @Override
    public String toString() {
        return "Thermostat{" +
                "задана t°=" + setTemperature +
                ", режим='" + mode + '\'' +
                ", поточна t°=" + currentTemperature +
                ", статус='" + getStatus() + '\'' +
                '}';
    }
}