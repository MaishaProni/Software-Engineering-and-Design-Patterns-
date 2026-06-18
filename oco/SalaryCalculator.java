

import java.util.List;

public class SalaryCalculator {

    private final List<BaseSalaryCalculator> salary;

    public SalaryCalculator(List<BaseSalaryCalculator> salary) {
        this.salary = salary    ;
    }

    public double calculateTotalSalaries() {
        double totalSalaries = 0.0;

        for (BaseSalaryCalculator calc : salary) {
            totalSalaries += calc.calculateSalary();
        }

        return totalSalaries;
    }
}
