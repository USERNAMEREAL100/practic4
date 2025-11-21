package smart_home;

public class Hub {
    private String ipAddress;
    private String protocol;
    private boolean active;
    private String log;

    public Hub(String ipAddress, String protocol, boolean active, String log) {
        this.ipAddress = ipAddress;
        this.protocol = protocol;
        this.active = active;
        this.log = log;
    }

    public void restart() {
        active = true;
        log += " Перезапуск виконано.";
        System.out.println("Хаб за адресою " + ipAddress + " перезапущено");
    }

    public void updateLog(String entry) {
        log += " " + entry;
        System.out.println("Лог хаба '" + ipAddress + "' оновлено: " + entry);
    }

    public String getStatus() {
        return active ? "Активний" : "Вимкнений";
    }

    void runTest() {
        System.out.println("Тестування хаба '" + ipAddress + "' з протоколом " + protocol);
    }

    @Override
    public String toString() {
        return "Хаб{" +
                "IP='" + ipAddress + '\'' +
                ", протокол='" + protocol + '\'' +
                ", статус='" + getStatus() + '\'' +
                ", лог='" + log + '\'' +
                '}';
    }
}