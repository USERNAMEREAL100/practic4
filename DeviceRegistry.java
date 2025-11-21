package smart_home;

import java.util.ArrayList;

public class DeviceRegistry {
    private ArrayList<Object> devices = new ArrayList<>();

    void addDevice(Object device) {
        devices.add(device);
    }

    public void showAll() {
        for (Object d : devices) {
            System.out.println(d);
        }
    }

    void packageTest() {
        System.out.println("Цей метод package-private доступний лише всередині пакету smart_home");
    }
}
