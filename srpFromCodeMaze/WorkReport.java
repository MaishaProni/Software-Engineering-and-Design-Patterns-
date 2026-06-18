package srpFromCodeMaze;
import java.util.ArrayList;
import java.util.List;

import FileSaver;

public class WorkReport implements IEntryManager<WorkReportEntry> {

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
            sb.append("Code: ")
              .append(entry.getProjectCode())
              .append(", Name: ")
              .append(entry.getProjectName())
              .append(", Hours: ")
              .append(entry.getSpentHours())
              .append(System.lineSeparator());
        }

        return sb.toString().trim();
    }

    public void savetofile(String directory, String filename) {
        FileSaver saver = new FileSaver();
        saver.saveToFile(directory, filename, this);
    }
}