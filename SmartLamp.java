package smart_home;

public class SmartLamp {
    private String lightColor;
    private int brightness;
    private boolean active;
    private int power;

    public SmartLamp(String lightColor, int brightness, boolean active, int power) {
        this.lightColor = lightColor;
        this.brightness = brightness;
        this.active = active;
        this.power = power;
    }

    public void turnOn() {
        active = true;
        System.out.println("Розумна лампа увімкнена. Колір світла: " + lightColor + ", яскравість: " + brightness);
    }

    public void turnOff() {
        active = false;
        System.out.println("Розумна лампа вимкнена");
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        System.out.println("Яскравість лампи встановлено на " + brightness);
    }

    public int getBrightness() {
        return brightness;
    }

    void runTest() {
        System.out.println("Тестування лампи з кольором світла: " + lightColor);
    }

    public String getStatus() {
        return active ? "Увімкнена" : "Вимкнена";
    }

    @Override
    public String toString() {
        return "Розумна лампа{" +
                "колір світла='" + lightColor + '\'' +
                ", яскравість=" + brightness +
                ", статус='" + getStatus() + '\'' +
                ", потужність=" + power +
                '}';
    }
}