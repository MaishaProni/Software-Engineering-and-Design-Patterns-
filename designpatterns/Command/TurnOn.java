public class TurnOn implements ICommand
{
private Bulb mBulb;
public TurnOn(Bulb bulb)
{
this.mBulb = bulb;
}
   public void Execute(){
    mBulb.TurnOn();
   }

   public void Undo(){
    mBulb.TurnOff();
   }
    
   public void Redo(){
    Execute();
   }
}