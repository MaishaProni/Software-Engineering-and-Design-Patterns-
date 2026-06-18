import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import srpFromCodeMaze.WorkReport;
import srpFromCodeMaze.WorkReportEntry;

class WorkReportEntry {
    private String projectCode;
    private String projectName;
    private int spentHours;

    public WorkReportEntry(String projectCode, String projectName, int spentHours) {
        this.projectCode = projectCode;
        this.projectName = projectName;
        this.spentHours = spentHours;
    }

    @Override
    public String toString() {
        return "Code: " + projectCode +
               ", Name: " + projectName +
               ", Hours: " + spentHours;
    }
}

class WorkReport {
    private final List<WorkReportEntry> entries;

    public WorkReport() {
        entries = new ArrayList<>();
    }

    public void addEntry(WorkReportEntry entry) {
        entries.add(entry);
    }

    public void removeEntryAt(int index) {
        entries.remove(index);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (WorkReportEntry entry : entries) {
            sb.append(entry).append(System.lineSeparator());
        }

        return sb.toString();
    }
}

class FileSaver {

    public void saveToFile(String directoryPath,
                           String fileName,
                           WorkReport report) throws IOException {

        File directory = new File(directoryPath);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        FileWriter writer =
                new FileWriter(directoryPath + File.separator + fileName);

        writer.write(report.toString());
        writer.close();
    }
}

public class Main {
    public static void main(String[] args) {

        WorkReport report = new WorkReport();

        report.addEntry(
                new WorkReportEntry("123Ds", "Project1", 5));

        report.addEntry(
                new WorkReportEntry("987Fc", "Project2", 3));

        System.out.println(report);

        FileSaver saver = new FileSaver();

        try {
            saver.saveToFile("Reports",
                    "WorkReport.txt",
                    report);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}