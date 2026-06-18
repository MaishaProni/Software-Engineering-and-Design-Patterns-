import java.io.Console;
import java.util.ArrayList;
import java.util.List;

public class program2 {

    public static void main(String[] args) {

        ArrayList<ComputerMonitor> monitors = new ArrayList<>();

        monitors.add(new ComputerMonitor("Samsung S345", Screen.CURVEDSCREEN, MonitorType.OLED));
        monitors.add(new ComputerMonitor("Philips P532", Screen.WIDESCREEN, MonitorType.LCD));
        monitors.add(new ComputerMonitor("LG L888", Screen.WIDESCREEN, MonitorType.LED));
        monitors.add(new ComputerMonitor("Samsung S999", Screen.WIDESCREEN, MonitorType.OLED));
        monitors.add(new ComputerMonitor("Dell D2J47", Screen.CURVEDSCREEN, MonitorType.LCD));

       var filter = new MonitorFilter();

ArrayList<ComputerMonitor> lcdMonitors = filter.filter(monitors, new MonitorTypeSpecification(MonitorType.LCD));
System.out.println("All LCD monitors");
for (ComputerMonitor monitor : lcdMonitors) {
    System.out.println("Name: " + monitor.getName() + ", Type: " + monitor.getType() + ", Screen: " + monitor.getScreen());
}
    }
}