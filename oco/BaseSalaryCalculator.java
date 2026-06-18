
public abstract class BaseSalaryCalculator {

    protected ocp developerReport;

    public BaseSalaryCalculator(ocp developerReport) {
        this.developerReport = developerReport;
    }

    public abstract double calculateSalary();
}