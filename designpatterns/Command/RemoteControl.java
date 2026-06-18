

public class RemoteControl {
    public void  submit(ICommand command){
        command.Execute();
    }
}
