class Light {

    public void on() {
        System.out.println("Light is ON");
    }

    public void off() {
        System.out.println("Light is OFF");
    }
}

interface Command{

    void execute();
    void undo();
    void redo();
}

class TurnOn implements Command{

    private Light light;

    public TurnOn(Light light){
        this.light = light;
    }

    public void execute(){
        light.on();
    }

    public void undo(){
        light.off();
    }

    public void redo(){
        light.on();
    }
}

class TurnOff implements Command{

    private Light light;

    public TurnOff(Light light){
        this.light = light;
    }

    public void execute(){
        light.off();
    }

    public void undo(){
        light.on();
    }

    public void redo(){
        light.off();
    }
}

class RemoteControl {

    Command lastCommand;

    public void submit(Command OnOrOffCommand){
        OnOrOffCommand.execute();

        lastCommand = OnOrOffCommand;
    }

    public void undo(){
        if(lastCommand != null){
            lastCommand.undo();
        }
    }

    public void redo(){
        if(lastCommand != null){
            lastCommand.redo();
        }
    }
}

public class OnorOff{
    
    public static void main(String[] args) {
        Light light = new Light();
        RemoteControl remoteControl = new RemoteControl();
        
        Command turnOnCommand = new TurnOn(light);
        Command turnOffCommand = new TurnOff(light);
        
        remoteControl.submit(turnOnCommand); // Output: Light is ON
        remoteControl.submit(turnOffCommand); // Output: Light is OFF
        remoteControl.undo(); // Output: Light is ON
        remoteControl.redo(); // Output: Light is OFF
    }
}
