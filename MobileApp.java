package smart_home;

public class MobileApp {
    private String version;
    private String profileSettings;
    private boolean voiceAssistantIntegration;
    private String supportedDevices;

    public MobileApp(String version, String profileSettings, boolean voiceAssistantIntegration, String supportedDevices) {
        this.version = version;
        this.profileSettings = profileSettings;
        this.voiceAssistantIntegration = voiceAssistantIntegration;
        this.supportedDevices = supportedDevices;
    }

    public void updateApp(String newVersion) {
        version = newVersion;
        System.out.println("Мобільний додаток оновлено до версії " + version);
    }

    public void syncSettings() {
        System.out.println("Налаштування профілю '" + profileSettings + "' синхронізовано з підтримуваними пристроями: " + supportedDevices);
    }

    public String getVersion() {
        return version;
    }

    public boolean isVoiceAssistantIntegration() {
        return voiceAssistantIntegration;
    }

    void runTest() {
        System.out.println("Тестування мобільного додатку версії " + version);
    }

    @Override
    public String toString() {
        return "Мобільний додаток{" +
                "версія='" + version + '\'' +
                ", налаштування профілю='" + profileSettings + '\'' +
                ", інтеграція з голосовим асистентом=" + (voiceAssistantIntegration ? "так" : "ні") +
                ", підтримувані пристрої='" + supportedDevices + '\'' +
                '}';
    }
}