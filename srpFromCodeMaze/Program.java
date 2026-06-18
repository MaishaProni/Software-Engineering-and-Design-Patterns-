package srpFromCodeMaze;
import java.io.Console;
import java.time.LocalDateTime;

public class Program {
    public static void main(String[] args) {

      var report = new WorkReport();
        report.addEntry(new WorkReportEntry("123Ds", "Project1", 5));
        report.addEntry(new WorkReportEntry("987Fc", "Project2", 3)     );
        var scheduler = new Schedular();
        scheduler.addEntry(new scheduleTask(1, "Do something now.", LocalDateTime.now().plusDays(5)));
        scheduler.addEntry(new scheduleTask(2, "Don't forget to...", LocalDateTime.now().plusDays(2)));
        System.out.println(report.toString());
        System.out.println(scheduler.toString());
        var saver = new FileSaver();
        saver.saveToFile("Reports", "WorkReport.txt", report);
        saver.saveToFile("Schedulers", "Schedule.txt", scheduler);
    }
}