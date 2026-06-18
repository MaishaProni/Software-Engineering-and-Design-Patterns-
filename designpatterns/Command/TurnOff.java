

public class TurnOff implements ICommand
{
private Bulb mBulb;
public TurnOff(Bulb bulb)   {
    this.mBulb = bulb;
}    
    public void Execute(){
     mBulb.TurnOff();
    }
    
    public void Undo(){
     mBulb.TurnOn();
    }
     
    public void Redo(){
     Execute();
    }

}
