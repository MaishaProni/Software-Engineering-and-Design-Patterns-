import java.util.ArrayList;

public class MonitorFilter implements IFilter<ComputerMonitor> {

    @Override
    public ArrayList<ComputerMonitor> filter(ArrayList<ComputerMonitor> monitors, Ispecification<ComputerMonitor> criteria) {
        ArrayList<ComputerMonitor> filtered = new ArrayList<>();
        for (ComputerMonitor monitor : monitors) {
            if (criteria.isSatisfiedBy(monitor)) {
                filtered.add(monitor);
            }
        }
        return filtered;
    }

}