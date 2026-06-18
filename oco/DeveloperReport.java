
public class DeveloperReport {

    private int id;
    private String name;
    private String level;
    private int workingHours;
    private double hourlyRate;

    public DeveloperReport() {
    }

    public DeveloperReport(int id, String name, String level, int workingHours, double hourlyRate) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }
}