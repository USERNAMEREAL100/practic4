package smart_home;

public class Device {
    protected String status;
    protected String location;

    public Device(String status, String location) {
        this.status = status;
        this.location = location;
    }

    void activate() {
        System.out.println("Device.activate() - Пристрій у " + location + " активовано");
        status = "Активний";
    }

    void deactivate() {
        System.out.println("Device.deactivate() - Пристрій у " + location + " вимкнено");
        status = "Вимкнений";
    }

    @Override
    public String toString() {
        return "Device{status='" + status + "', location='" + location + "'}";
    }
}