

public class ComputerFacade {
    
    private Computer computer;

    public ComputerFacade(Computer computer) {
        this.computer = computer;
    }

    public void TurnOn(){
        computer.GetElectricShock();
        computer.MakeSound();
        computer.ShowLoadingScreen();
        computer.Bam();
    }

    public void TurnOff(){
        computer.CloseEverything();
        computer.PullCurrent();
            computer.Sooth();
    }
}
