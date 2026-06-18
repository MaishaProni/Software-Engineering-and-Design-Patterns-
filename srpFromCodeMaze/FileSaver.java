import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {

    public <T extends IEntryManager> void saveToFile(String directoryPath, String fileName, T report) {
        try {
            File directory = new File(directoryPath);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            File file = new File(directory, fileName);

            FileWriter writer = new FileWriter(file);
            writer.write(report.toString());
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}