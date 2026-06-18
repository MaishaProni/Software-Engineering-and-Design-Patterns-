
public class JuniorDevSalaryCalculator extends BaseSalaryCalculator {

    public JuniorDevSalaryCalculator(ocp report) {
        super(report);
    }

    @Override
    public double calculateSalary() {
        return developerReport.getHourlyRate()
                * developerReport.getWorkingHours();
    }
    
}
