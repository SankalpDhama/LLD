import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Remote remote = new Remote();
        remote.add(new LightCommand());
        remote.add(new FanCommand());
        remote.pressButton(0);
        remote.pressButton(0);
    }
}

interface ICommand {
    void execute();

    void undo();

    boolean isOn();
}

class Remote {
    List<ICommand> buttons;

    Remote() {
        this.buttons = new ArrayList<>();
    }

    void pressButton(int ind) {
        if (buttons.size() <= ind) {
            System.out.println("Invalid");
        } else {
            if (!buttons.get(ind).isOn()) {
                buttons.get(ind).execute();
            } else {
                buttons.get(ind).undo();
            }
        }
    }

    void add(ICommand command) {
        buttons.add(command);
    }
}

class LightCommand implements ICommand {
    Light light;
    boolean isOn;

    LightCommand() {
        this.light = new Light();
        isOn=false;
    }

    public void execute() {
        light.on();
        this.isOn = true;
    }

    public void undo() {
        light.off();
        this.isOn = false;
    }

    public boolean isOn() {
        return this.isOn;
    }
}

class Light {
    Light() {

    }

    void on() {
        System.out.println("Switch on the light");
    }

    void off() {
        System.out.println("Switch off the light");
    }
}

class FanCommand implements ICommand {
    Fan fan;
    boolean isOn;
    FanCommand() {
        this.fan = new Fan();
        this.isOn=false;

    }

    public void execute() {
        fan.on();
        this.isOn=true;
    }

    public void undo() {
        fan.off();
        this.isOn=false;
    }

    public boolean isOn() {
        return this.isOn;
    }
}

class Fan {
    Fan() {

    }

    void on() {
        System.out.println("Switch on the Fan");
    }

    void off() {
        System.out.println("Switch off the Fan");
    }
}