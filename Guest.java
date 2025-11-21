package smart_home;

public class Guest extends Account {
    protected String accessDuration;
    protected String allowedActions;
    protected String accessStatus;

    public Guest(String name, String accessDuration, String allowedActions, String accessStatus) {
        super(name);
        this.accessDuration = accessDuration;
        this.allowedActions = allowedActions;
        this.accessStatus = accessStatus;
    }

    public void extendAccess(int additionalHours) {
        accessDuration = accessDuration + " +" + additionalHours + " годин";
    }

    public void revokeAccess() {
        accessStatus = "Неактивний";
    }

    @Override
    public void runTest() {
        System.out.println("Тестування Guest: " + name + ", статус: " + accessStatus);
    }

    @Override
    public String toString() {
        return "Guest{" +
                "ім'я='" + name + '\'' +
                ", тривалість доступу='" + accessDuration + '\'' +
                ", дозволені дії='" + allowedActions + '\'' +
                ", статус='" + accessStatus + '\'' +
                '}';
    }
}
