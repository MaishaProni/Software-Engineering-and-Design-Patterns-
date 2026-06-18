import java.util.ArrayList;
import java.util.List;

class ocp {
    private int id;
    private String name;
    private String level;
    private int workingHours;
    private double hourlyRate;

    public ocp(int id, String name, String level,
                           int workingHours, double hourlyRate) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}

class SalaryCalculator {
    private List<basesalarycalculator> baseReports;

    public SalaryCalculator(List<basesalarycalculator> baseReports) {
        this.baseReports = baseReports;
    }

    public double calculateTotalSalaries() {
        double totalSalaries = 0.0;

        for (basesalarycalculator baseReport : baseReports) {
            totalSalaries += baseReport.calculateTotalSalaries();
        }

        return totalSalaries;
    }
}

abstract class basesalarycalculator{
    protected ocp developerReport;
    public basesalarycalculator(ocp developerReport) {
        this.developerReport = developerReport;
    }
    public abstract double calculateTotalSalaries();
}

class juniorSalaryCalculator extends basesalarycalculator{
    
    ocp developerReport;
  
    public juniorSalaryCalculator(ocp developerReport) {
        super(developerReport);
        this.developerReport = developerReport;
    }

    public double calculateTotalSalaries() {

        return developerReport.getHourlyRate()
                         * developerReport.getWorkingHours();


    }
}
class seniorSalaryCalculator extends basesalarycalculator{
    
    ocp developerReport;
  
    public seniorSalaryCalculator(ocp developerReport) {
        super(developerReport);
        this.developerReport = developerReport;
    }

    public double calculateTotalSalaries() {

        return developerReport.getHourlyRate()*1.2
                         * developerReport.getWorkingHours();

    }  
}

public class ocpDemo {
    public static void main(String[] args) {

        List<basesalarycalculator> baseReports = new ArrayList<>();

        baseReports.add(
                new seniorSalaryCalculator(
                        new ocp(
                                1,
                                "Dev1",
                        "Senior developer",
                        160,
                        30.5)));

        baseReports.add(
                new juniorSalaryCalculator(
                        new ocp(
                                2,
                                "Dev2",
                                "Junior developer",
                                150,
                        20)));

        baseReports.add(
                new seniorSalaryCalculator(
                        new ocp(
                                3,
                        "Dev3",
                        "Senior developer",
                        180,
                        30.5)));

        SalaryCalculator calculator =
                new SalaryCalculator(baseReports);

        System.out.println(
                "Sum of all the developer salaries is "
                + calculator.calculateTotalSalaries()
                + " dollars");
    }
}