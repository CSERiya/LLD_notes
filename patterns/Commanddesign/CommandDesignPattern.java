package patterns.Commanddesign;

interface Command {
    void execute();

    void undo();
}

class Light {
    public void on() {
        System.out.println("Light on!");
    }

    public void off() {
        System.out.println("Light off!");
    }
}

class Fan {
    public void on() {
        System.out.println("Fan on!");
    }

    public void off() {
        System.out.println("Fan off!");
    }
}

class LightCommand implements Command {
    private Light light;

    public LightCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.on();
    }

    public void undo() {
        light.off();
    }
}

class FanCommand implements Command {
    private Fan fan;

    public FanCommand(Fan fan) {
        this.fan = fan;
    }

    public void execute() {
        fan.on();
    }

    public void undo() {
        fan.off();
    }
}

class Remote {
    private static final int numButtons = 4;
    private Command[] buttons;
    private boolean[] buttonPressed;

    public Remote() {
        buttons = new Command[numButtons];
        buttonPressed = new boolean[numButtons];
        for (int i = 0; i < numButtons; i++) {
            buttons[i] = null;
            buttonPressed[i] = false;
        }
    }

    public void setCommand(int idx, Command cmd) {
        if (idx >= 0 && idx < numButtons) {
            buttons[idx] = cmd;
            buttonPressed[idx] = false;
        }
    }

    public void pressButton(int idx) {
        if (idx >= 0 && idx < numButtons && buttons[idx] != null) {
            if (!buttonPressed[idx]) {
                buttons[idx].execute();
            } else {
                buttons[idx].undo();
            }
            buttonPressed[idx] = !buttonPressed[idx];
        } else {
            System.out.println("No command assigned at button " + idx);
        }
    }
}

public class CommandDesignPattern {
    public static void main(String[] args) {
        Light bathroomLight = new Light();
        Fan tableFan = new Fan();

        Remote remote = new Remote();

        remote.setCommand(0, new LightCommand(bathroomLight));
        remote.setCommand(1, new FanCommand(tableFan));

        System.out.print("--- Toggling Light Button 0 ---");
        remote.pressButton(0); // on
        remote.pressButton(0); // off

        System.out.print("--- Toggling Fan Button 1 ---");
        remote.pressButton(1); // on
        remote.pressButton(1); // off

        System.out.print("--- Pressing Unassigned Button 2 ---");
        remote.pressButton(2);
    }
}