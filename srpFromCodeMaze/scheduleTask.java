package srpFromCodeMaze;
import java.time.LocalDateTime;

public class scheduleTask {

    private int taskId;
    private String content;
    private LocalDateTime executeOn;

    public scheduleTask() {
    }

    public scheduleTask(int taskId, String content, LocalDateTime executeOn) {
        this.taskId = taskId;
        this.content = content;
        this.executeOn = executeOn;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getExecuteOn() {
        return executeOn;
    }

    public void setExecuteOn(LocalDateTime executeOn) {
        this.executeOn = executeOn;
    }
}