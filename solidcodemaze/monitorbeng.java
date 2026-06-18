import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

enum MonitorType {
    OLED,
    LCD,
    LED
}

enum Screen {
    WIDE_SCREEN,
    CURVED_SCREEN
}

class ComputerMonitor {
    private String name;
    private MonitorType type;
    private Screen screen;

    public ComputerMonitor(String name, MonitorType type, Screen screen) {
        this.name = name;
        this.type = type;
        this.screen = screen;
    }

    public String getName() {
        return name;
    }

    public MonitorType getType() {
        return type;
    }

    public Screen getScreen() {
        return screen;
    }
}

interface ISpecification{

    boolean isSatisfiedBy(ComputerMonitor item);
}

interface IFilter{
    List<ComputerMonitor> filterby(List<ComputerMonitor> monitors, ISpecification specification);
}

class MonitorFilter implements IFilter {

    public List<ComputerMonitor> filterby(
            List<ComputerMonitor> monitors,
            ISpecification specification) {

        return monitors.stream()
                .filter(specification::isSatisfiedBy)
                .collect(Collectors.toList());
    }
}

class monitorTypeSpecification implements ISpecification {
    private MonitorType type;

    public monitorTypeSpecification(MonitorType type) {
        this.type = type;
    }

    @Override
    public boolean isSatisfiedBy(ComputerMonitor item) {
        return item.getType() == type;
    }
}

class screenSpecification implements ISpecification {
    private Screen screen;

    public screenSpecification(Screen screen) {
        this.screen = screen;
    }

    @Override
    public boolean isSatisfiedBy(ComputerMonitor item) {
        return item.getScreen() == screen;
    }
}

public class monitorbeng {
    public static void main(String[] args) {

        List<ComputerMonitor> monitors = new ArrayList<>();

        monitors.add(new ComputerMonitor(
                "Samsung S345",
                MonitorType.OLED,
                Screen.CURVED_SCREEN));

        monitors.add(new ComputerMonitor(
                "Philips P532",
                MonitorType.LCD,
                Screen.WIDE_SCREEN));

        monitors.add(new ComputerMonitor(
                "LG L888",
                MonitorType.LED,
                Screen.WIDE_SCREEN));

        monitors.add(new ComputerMonitor(
                "Samsung S999",
                MonitorType.OLED,
                Screen.WIDE_SCREEN));

        monitors.add(new ComputerMonitor(
                "Dell D2J47",
                MonitorType.LCD,
                Screen.CURVED_SCREEN));

        MonitorFilter filter = new MonitorFilter();

        List<ComputerMonitor> lcdMonitors =
                filter.filterby (monitors, new monitorTypeSpecification(MonitorType.LCD));

        System.out.println("All LCD monitors");

        for (ComputerMonitor monitor : lcdMonitors) {
            System.out.println(
                    "Name: " + monitor.getName() +
                    ", Type: " + monitor.getType() +
                    ", Screen: " + monitor.getScreen());
        }
    }
}