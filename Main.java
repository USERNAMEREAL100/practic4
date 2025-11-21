package smart_home;

public class Main {
    public static void main(String[] args) {
        User user = new User("Volodar", "Admin", "pdanilo@gmail.com", "Темна тема", 5);
        user.updateProfile("Світла тема");
        user.changeAccessLevel(6);
        System.out.println(user);
        user.runTest();

        Guest guest = new Guest("Гість", "24 години", "Перегляд", "Активний");
        guest.extendAccess(48);
        guest.revokeAccess();
        System.out.println(guest);

        MotionSensor motionSensor = new MotionSensor(5, "Вітальня", true, 10);
        TemperatureSensor tempSensor = new TemperatureSensor("Кухня", 0.5, "0-50°C", "Кухня");
        Thermostat thermostat = new Thermostat(22.5, "Обігрів", 21.0, true);

        Sensor[] sensors = {motionSensor, tempSensor, thermostat};
        for (Sensor s : sensors) {
            s.calibrate();
            s.runTest();
            s.reset();
            System.out.println(s);
        }

        SecurityDevice camera = new Camera(120, true, "Хмара");
        SecurityDevice alarm = new Alarm("Бурґлар", 80);
        SecurityDevice lock = new SmartLock("Відбиток пальця");

        SecurityDevice[] securityDevices = {camera, alarm, lock};
        for (SecurityDevice d : securityDevices) {
            d.turnOn();   
            d.runTest();  
            d.turnOff();
            System.out.println(d); 
        }

        SmartLamp lamp = new SmartLamp("Теплий білий", 80, false, 10);
        lamp.turnOn();
        lamp.setBrightness(100);
        lamp.turnOff();
        System.out.println(lamp);
        lamp.runTest();

        SmartSocket socket = new SmartSocket(50, true, 2000);
        socket.turnOn();
        socket.setEnergyConsumption(1000);
        socket.turnOff();
        System.out.println(socket);
        socket.runTest();

        SmartFridge fridge = new SmartFridge(4.0, "Молоко, Яйця, Сир", 2, true);
        fridge.setTemperature(3.5);
        fridge.addProduct("Йогурт");
        fridge.removeProduct("Сир");
        fridge.openDoor();
        fridge.closeDoor();
        System.out.println(fridge);
        fridge.runTest();

        RobotVacuum vacuum = new RobotVacuum(80, "Авто", true, "Карта вітальні");
        vacuum.startCleaning();
        vacuum.setMode("Тихий");
        vacuum.returnToDock();
        System.out.println(vacuum);
        vacuum.runTest();

        Automation automation = new Automation("Нічний режим", "22:00-06:00", "Вимкнути світло");
        automation.activate();
        automation.updateActions("Увімкнути охоронну систему");
        automation.deactivate();
        System.out.println(automation);
        automation.runTest();

        DeviceRegistry registry = new DeviceRegistry();
        registry.addDevice(user);
        registry.addDevice(guest);
        registry.addDevice(motionSensor);
        registry.addDevice(tempSensor);
        registry.addDevice(thermostat);
        registry.addDevice(lamp);
        registry.addDevice(socket);
        registry.addDevice(fridge);
        registry.addDevice(vacuum);
        registry.addDevice(automation);
        registry.addDevice(camera);
        registry.addDevice(alarm);
        registry.addDevice(lock);

        registry.packageTest(); 

        registry.showAll();
    }
}
