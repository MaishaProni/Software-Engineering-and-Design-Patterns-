import java.util.ArrayList;

public class program {

    public static void main(String[] args) {

        ArrayList<BaseSalaryCalculator> devCalculations = new ArrayList<>();

        devCalculations.add(new SeniorDevSalaryCalculator(
                new ocp(1, "Dev1", "Senior developer", 160, 30.5)
        ));

        devCalculations.add(new JuniorDevSalaryCalculator(
                new ocp(2, "Dev2", "Junior developer", 150, 20)
        ));

        devCalculations.add(new SeniorDevSalaryCalculator(
                new ocp(3, "Dev3", "Senior developer", 180, 30.5)
        ));

        SalaryCalculator calculator = new SalaryCalculator(devCalculations);

        System.out.println("Sum of all the developer salaries is " +
                calculator.calculateTotalSalaries() + " dollars");
    }
}