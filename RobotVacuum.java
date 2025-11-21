package smart_home;

public class RobotVacuum {
    private int batteryLevel;
    private String mode;
    private boolean active;
    private String map;

    public RobotVacuum(int batteryLevel, String mode, boolean active, String map) {
        this.batteryLevel = batteryLevel;
        this.mode = mode;
        this.active = active;
        this.map = map;
    }

    public void startCleaning() {
        if (batteryLevel > 10) {
            active = true;
            System.out.println("Робот-пилосос почав прибирання у режимі '" + mode + "'");
        } else {
            System.out.println("Батарея низька, підзарядіть робот-пилосос");
        }
    }

    public void returnToDock() {
        active = false;
        System.out.println("Робот-пилосос повернувся на зарядну станцію");
    }

    public void setMode(String mode) {
        this.mode = mode;
        System.out.println("Режим робот-пилососа змінено на '" + mode + "'");
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    void runTest() {
        System.out.println("Тестування робот-пилососа на карті: " + map);
    }

    public String getStatus() {
        return active ? "Активний" : "Вимкнений";
    }

    @Override
    public String toString() {
        return "Робот-пилосос{" +
                "рівень батареї=" + batteryLevel +
                ", режим='" + mode + '\'' +
                ", статус='" + getStatus() + '\'' +
                ", карта='" + map + '\'' +
                '}';
    }
}