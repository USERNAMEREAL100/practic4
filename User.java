package smart_home;

public class User extends Account {
    protected String role;
    protected String contactInfo;
    protected String profileSettings;
    protected int accessLevel;

    public User(String name, String role, String contactInfo, String profileSettings, int accessLevel) {
        super(name);
        this.role = role;
        this.contactInfo = contactInfo;
        this.profileSettings = profileSettings;
        this.accessLevel = accessLevel;
    }

    public void updateProfile(String newSettings) {
        profileSettings = newSettings;
        System.out.println("Профіль '" + name + "' оновлено: " + profileSettings);
    }

    public void changeAccessLevel(int level) {
        accessLevel = level;
        System.out.println("Новий рівень доступу для '" + name + "': " + accessLevel);
    }

    @Override
    public void runTest() {
        System.out.println("Тестування User: " + name + ", роль: " + role);
    }

    @Override
    public String toString() {
        return "User{" +
                "ім'я='" + name + '\'' +
                ", роль='" + role + '\'' +
                ", контактна інформація='" + contactInfo + '\'' +
                ", налаштування='" + profileSettings + '\'' +
                ", рівень доступу=" + accessLevel +
                '}';
    }
}
