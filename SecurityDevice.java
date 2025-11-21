package smart_home;

public abstract class SecurityDevice {
    protected boolean active;

    public SecurityDevice() {
        this.active = false;
    }

    public void turnOn() {
        active = true;
        System.out.println("Пристрій безпеки увімкнено");
    }

    public void turnOff() {
        active = false;
        System.out.println("Пристрій безпеки вимкнено");
    }

    public String getStatus() {
        return active ? "Увімкнено" : "Вимкнено";
    }

    abstract void runTest();
}
