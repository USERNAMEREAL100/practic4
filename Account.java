package smart_home;

public class Account {
    protected String name;

    public Account(String name) {
        this.name = name;
    }

    public void runTest() {
        System.out.println("Тест облікового запису: " + name);
    }

    public void showInfo() {
        System.out.println("Account info: name=" + name);
    }

    @Override
    public String toString() {
        return "Account{name='" + name + "'}";
    }
}
