package smart_home;

public class TemperatureSensor extends Sensor {
    private double accuracy;
    private String range;

    public TemperatureSensor(String coverageArea, double accuracy, String range, String location) {
        super(location, true);
        this.accuracy = accuracy;
        this.range = range;
    }

    @Override
    public void calibrate() {
        System.out.println("Калібрування TemperatureSensor у зоні '" + location +
                "' з точністю " + accuracy);
    }

    @Override
    public void runTest() {
        System.out.println("Тест TemperatureSensor у локації: " + location);
    }

    @Override
    public String toString() {
        return "TemperatureSensor{" +
                "зона='" + location + '\'' +
                ", точність=" + accuracy +
                ", діапазон='" + range + '\'' +
                ", статус='" + getStatus() + '\'' +
                '}';
    }
}