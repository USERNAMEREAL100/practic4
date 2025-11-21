package smart_home;

public class SmartLock extends SecurityDevice {
    private String authenticationMethod;
    private boolean locked;
    private String accessHistory;

    public SmartLock(String authenticationMethod) {
        super();
        this.authenticationMethod = authenticationMethod;
        this.locked = true;
        this.accessHistory = "";
    }

    @Override
    public void turnOn() {
        unlock();
    }

    @Override
    public void turnOff() {
        lock();
    }

    public void lock() {
        locked = true;
        active = false;
        accessHistory += " Двері заблоковано.";
        System.out.println("Двері заблоковано методом: " + authenticationMethod);
    }

    public void unlock() {
        locked = false;
        active = true;
        accessHistory += " Двері розблоковано.";
        System.out.println("Двері розблоковано методом: " + authenticationMethod);
    }

    @Override
    void runTest() {
        System.out.println("Тестування замка з методом автентифікації: " + authenticationMethod);
    }

    @Override
    public String toString() {
        return "Розумний замок{" +
                "метод автентифікації='" + authenticationMethod + '\'' +
                ", статус='" + getStatus() + '\'' +
                ", історія доступу='" + accessHistory + '\'' +
                '}';
    }
}
