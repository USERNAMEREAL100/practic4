package smart_home;

public abstract class Sensor {
    protected boolean active;
    protected String location;

    public Sensor(String location, boolean active) {
        this.location = location;
        this.active = active;
    }

    public void reset() {
        active = true;
        System.out.println("Сенсор у локації '" + location + "' скинуто та активовано");
    }

    public String getStatus() {
        return active ? "Активний" : "Вимкнений";
    }

    public abstract void calibrate();

    public void runTest() {
        System.out.println("Тестування сенсора у локації '" + location + "'");
    }

    @Override
    public String toString() {
        return "Sensor{" +
                "локація='" + location + '\'' +
                ", статус='" + getStatus() + '\'' +
                '}';
    }
}