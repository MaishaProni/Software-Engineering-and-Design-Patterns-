
public class MonitorTypeSpecification implements Ispecification<ComputerMonitor> {
    private MonitorType type;

    public MonitorTypeSpecification(MonitorType type) {
        this.type = type;
    }

    @Override
    public boolean isSatisfiedBy(ComputerMonitor item) {
        return item.getType() == type;
    }
}
