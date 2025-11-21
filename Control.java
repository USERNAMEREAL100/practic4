package smart_home;

public class Control {
    protected String controlType;

    public Control(String controlType) {
        this.controlType = controlType;
    }

    void sendCommand(Device device, String command) {
        System.out.println("Control.sendCommand() - Команда '" + command + "' надіслана до пристрою у " + device.location);
        if (command.equalsIgnoreCase("activate")) {
            device.activate();
        } else if (command.equalsIgnoreCase("deactivate")) {
            device.deactivate();
        } else {
            System.out.println("Control.sendCommand() - Невідома команда для пристрою у " + device.location);
        }
    }

    @Override
    public String toString() {
        return "Control{controlType='" + controlType + "'}";
    }
}