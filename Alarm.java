package smart_home;

public class Alarm extends SecurityDevice {
    private String alarmType;
    private int volume;

    public Alarm(String alarmType, int volume) {
        super();
        this.alarmType = alarmType;
        this.volume = volume;
    }

    @Override
    public void turnOn() {
        active = true;
        System.out.println(alarmType + " сигналізація активована на гучності " + volume);
    }

    @Override
    public void turnOff() {
        active = false;
        System.out.println(alarmType + " сигналізація деактивована");
    }

    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) this.volume = volume;
        else System.out.println("Гучність повинна бути між 0 та 100");
    }

    @Override
    void runTest() {
        System.out.println(alarmType + " спрацював тест сигналізації");
    }

    @Override
    public String toString() {
        return "Alarm{" +
                "тип='" + alarmType + '\'' +
                ", гучність=" + volume +
                ", статус='" + getStatus() + '\'' +
                '}';
    }
}
