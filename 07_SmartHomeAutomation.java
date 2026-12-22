abstract class SmartDevice {
    private final String deviceId;
    protected boolean isOn;

    SmartDevice(String deviceId) {
        this.deviceId = deviceId;
    }

    void switchOff() {
        isOn = false;
        System.out.println(deviceId + " is OFF");
    }

    abstract void switchOn();
}

class Light extends SmartDevice {
    Light(String id) {
        super(id);
    }

    void switchOn() {
        isOn = true;
        System.out.println("Light is ON");
    }
}

class Fan extends SmartDevice {
    Fan(String id) {
        super(id);
    }

    void switchOn() {
        isOn = true;
        System.out.println("Fan is ON and rotating");
    }
}

class AirConditioner extends SmartDevice {
    AirConditioner(String id) {
        super(id);
    }

    void switchOn() {
        isOn = true;
        System.out.println("Air conditioner is ON and cooling");
    }
}

public class SmartHomeAutomation {
    public static void main(String[] args) {
        SmartDevice light = new Light("L101");
        SmartDevice fan = new Fan("F101");
        SmartDevice ac = new AirConditioner("AC101");

        light.switchOn();
        light.switchOff();

        fan.switchOn();
        fan.switchOff();

        ac.switchOn();
        ac.switchOff();
    }
}
