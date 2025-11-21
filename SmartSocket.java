package smart_home;

public class SmartSocket {
    private int energyConsumption;
    private boolean active;
    private int maxLoad;

    public SmartSocket(int energyConsumption, boolean active, int maxLoad) {
        this.energyConsumption = energyConsumption;
        this.active = active;
        this.maxLoad = maxLoad;
    }

    public void turnOn() {
        active = true;
        System.out.println("Розумна розетка увімкнена. Поточне споживання енергії: " + energyConsumption + " Вт");
    }

    public void turnOff() {
        active = false;
        System.out.println("Розумна розетка вимкнена");
    }

    public void setEnergyConsumption(int energy) {
        if (energy <= maxLoad) {
            energyConsumption = energy;
            System.out.println("Споживання енергії встановлено на " + energyConsumption + " Вт");
        } else {
            System.out.println("Перевищено максимальне навантаження!");
        }
    }

    public int getEnergyConsumption() {
        return energyConsumption;
    }

    void runTest() {
        System.out.println("Тестування розумної розетки з макс. навантаженням " + maxLoad + " Вт");
    }

    public String getStatus() {
        return active ? "Увімкнена" : "Вимкнена";
    }

    @Override
    public String toString() {
        return "Розумна розетка{" +
                "споживання енергії=" + energyConsumption +
                ", статус='" + getStatus() + '\'' +
                ", макс. навантаження=" + maxLoad +
                '}';
    }
}