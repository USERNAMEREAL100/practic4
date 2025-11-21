package smart_home;

public class MotionSensor extends Sensor {
    private int sensitivity;
    private int powerConsumption;

    public MotionSensor(int sensitivity, String coverageArea, boolean active, int powerConsumption) {
        super(coverageArea, active);
        this.sensitivity = sensitivity;
        this.powerConsumption = powerConsumption;
    }

    @Override
    public void calibrate() {
        System.out.println("Калібрування MotionSensor у зоні '" + location +
                "' з чутливістю " + sensitivity);
    }

    @Override
    public void runTest() {
        System.out.println("Тест MotionSensor у зоні '" + location + "'");
    }

    @Override
    public String toString() {
        return "MotionSensor{" +
                "чутливість=" + sensitivity +
                ", зона='" + location + '\'' +
                ", статус='" + getStatus() + '\'' +
                ", споживання=" + powerConsumption +
                '}';
    }
}
