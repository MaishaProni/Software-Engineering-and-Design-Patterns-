public class SeniorDevSalaryCalculator extends BaseSalaryCalculator {

    public SeniorDevSalaryCalculator(ocp report) {
        super(report);
    }

    @Override
    public double calculateSalary() {
        return developerReport.getHourlyRate()
                * developerReport.getWorkingHours()
                * 1.2;
    }
}