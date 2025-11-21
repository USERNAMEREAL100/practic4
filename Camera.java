package smart_home;

public class Camera extends SecurityDevice {
    private int viewingAngle;
    private boolean nightMode;
    private String storageMode;

    public Camera(int viewingAngle, boolean nightMode, String storageMode) {
        super();
        this.viewingAngle = viewingAngle;
        this.nightMode = nightMode;
        this.storageMode = storageMode;
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Камера увімкнена. Нічний режим: " + (nightMode ? "увімкнено" : "вимкнено"));
    }

    @Override
    public void turnOff() {
        super.turnOff();
        System.out.println("Камера вимкнена");
    }

    @Override
    void runTest() {
        System.out.println("Тестування камери з кутом огляду " + viewingAngle);
    }

    @Override
    public String toString() {
        return "Камера{" +
                "кут огляду=" + viewingAngle +
                ", нічний режим=" + (nightMode ? "увімкнено" : "вимкнено") +
                ", режим зберігання='" + storageMode + '\'' +
                ", статус='" + getStatus() + '\'' +
                '}';
    }
}