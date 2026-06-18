public class ComputerMonitor {

    private String name;
    private MonitorType type;
    private Screen screen;

    public ComputerMonitor() {}

    public ComputerMonitor(String name, Screen screen, MonitorType type) {
        this.name = name;
        this.screen = screen;
        this.type = type;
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

    public void setName(String name) {
        this.name = name;
    }

    public void setType(MonitorType type) {
        this.type = type;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }
}

