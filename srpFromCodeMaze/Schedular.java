package srpFromCodeMaze;
import java.util.ArrayList;
import java.util.List;


public class Schedular implements IEntryManager<scheduleTask> {

    private List<scheduleTask> tasks;

    public Schedular() {
        this.tasks=new ArrayList<>();
    }

    @Override
    public void addEntry(scheduleTask entry) {
        tasks.add(entry);
    }

    @Override
    public void removeEntryAt(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (scheduleTask task : tasks) {
            sb.append("Task ID: ").append(task.getTaskId())
                    .append(", Content: ").append(task.getContent())
                    .append(", Execute On: ").append(task.getExecuteOn())
                    .append("\n");
        }
        return sb.toString();
    }
    
}
