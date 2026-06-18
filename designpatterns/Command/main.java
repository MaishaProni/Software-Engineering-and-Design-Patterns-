

public class main {

    public static void main(String[] args) {
        Bulb bulb = new Bulb();
        RemoteControl remoteControl = new RemoteControl();
        
        ICommand turnOnCommand = new TurnOn(bulb);
        ICommand turnOffCommand = new TurnOff(bulb);
        
        remoteControl.submit(turnOnCommand); // Output: Bulb has been lit
        remoteControl.submit(turnOffCommand); // Output: Darkness!
    }
    
}
