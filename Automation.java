package smart_home;

public class Automation {
    private String name;
    private String conditions;
    private String actions;
    private boolean active;

    public Automation(String name, String conditions, String actions) {
        this.name = name;
        this.conditions = conditions;
        this.actions = actions;
        this.active = false;
    }

    public void activate() {
        active = true;
        System.out.println("Автоматизація '" + name + "' активована за умов: " + conditions);
    }

    public void deactivate() {
        active = false;
        System.out.println("Автоматизація '" + name + "' вимкнена");
    }

    public void updateActions(String newActions) {
        this.actions = newActions;
        System.out.println("Дії автоматизації '" + name + "' оновлено: " + actions);
    }

    public String getStatus() {
        return active ? "Активна" : "Вимкнена";
    }

    void runTest() {
        System.out.println("Тестування автоматизації '" + name + "' із діями: " + actions);
    }

    @Override
    public String toString() {
        return "Автоматизація{" +
                "назва='" + name + '\'' +
                ", умови='" + conditions + '\'' +
                ", дії='" + actions + '\'' +
                ", статус='" + getStatus() + '\'' +
                '}';
    }
}