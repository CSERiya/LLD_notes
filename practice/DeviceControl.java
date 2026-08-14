package practice;

abstract class Device {
    private boolean isOn = false;

    protected boolean isOn() {
        return isOn;
    }

    protected void setState(boolean state) {
        this.isOn = state;
    }

    abstract void turnOn();

    abstract void turnOff();
}

class Fan extends Device {
    public void turnOn() {
        if (isOn())
            return;
        setState(true);
        System.out.println("Fan is on!");
    }

    public void turnOff() {
        if (!isOn())
            return;
        setState(false);
        System.out.println("Fan is off!");
    }
}

class Light extends Device {
    public void turnOn() {
        if (isOn())
            return;
        setState(true);
        System.out.println("Light is on!");
    }

    public void turnOff() {
        if (!isOn())
            return;
        setState(false);
        System.out.println("Light is off!");
    }
}

class DeviceController {
    public void operate(Device device) {
        device.turnOn();
        device.turnOff();
    }
}

public class DeviceControl {
    public static void main(String[] args) {
        DeviceController controller = new DeviceController();

        Device Fan = new Fan();
        Device Light = new Light();

        controller.operate(Fan);
        controller.operate(Light);
    }
}
