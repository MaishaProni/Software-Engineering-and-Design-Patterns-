import java.util.List;
import java.util.ArrayList;

enum Gender
{
    Male,
    Female
}

enum Position
{
    Administrator,
    Manager,
    Executive
}

class Employee
{
    public String Name;
    public Gender Gender;
    public Position Position;

    public Employee(String name, Gender gender, Position position)
    {
        this.Name = name;           

        this.Gender = gender;   
        this.Position = position;
    }   
    public String getName()
    {
        return this.Name;
    }
    public void setname(String name)
    {
        this.Name = name;
    }
    public Gender getGender()
    {
        return this.Gender;
    }
    public void setGender(Gender gender)
    {
        this.Gender = gender;
    }
    public Position getPosition()
    {
        return this.Position;
    }
    public void setPosition(Position position)
    {
        this.Position = position;
    }

}
// //low level class
// class EmployeeManager{

//     private ArrayList<Employee> employees;

//     public EmployeeManager(){
//         this.employees = new ArrayList<Employee>();
//     }

//     public void addEmployee(Employee employee){
//         this.employees.add(employee);
//     }

//     public List <Employee> getEmployees(){
//         return this.employees;
//     }
// }

// //high level class //bad
// class EmployeeReport{

//     private EmployeeManager employeeManager;

//     public EmployeeReport(EmployeeManager employeeManager){
//         this.employeeManager = employeeManager;
//     }

//     public void countFemaleManagersReport(){
//         // Logic to generate report using employeeManager
//         System.out.println("Generating female managers report...");
       
//         int count = 0;
//         for(Employee employee : employeeManager.getEmployees()){
//             if(employee.getGender() == Gender.Female && employee.getPosition() == Position.Manager){
//                 count++;
//             }
//         }       
//         System.out.println("Number of female managers: " + count);
//     }
// }
// public class EmployeeMa{

//     public static void main(String[] args) {
//         EmployeeManager employeeManager = new EmployeeManager();
//         employeeManager.addEmployee(new Employee("John Doe", Gender.Male, Position.Manager));
//         employeeManager.addEmployee(new Employee("Jane Smith", Gender.Female, Position.Manager));
//         employeeManager.addEmployee(new Employee("Bob Johnson", Gender.Male, Position.Executive));

//         EmployeeReport report = new EmployeeReport(employeeManager);
//         report.countFemaleManagersReport();
//     }
// }

//good


interface EmployeeRepository{
    List<Employee> getEmployeesbygenderandposition(Gender gender, Position position);
}
//low level class
class EmployeeManager implements EmployeeRepository{

    private ArrayList<Employee> employees;

    public EmployeeManager(){
        this.employees = new ArrayList<Employee>();
    }

    public void addEmployee(Employee employee){
        this.employees.add(employee);
    }

    public List <Employee> getEmployeesbygenderandposition(Gender gender, Position position){

        List<Employee> filteredEmployees = new ArrayList<Employee>();
        for(Employee employee : this.employees){
            if(employee.getGender() == gender && employee.getPosition() == position){
                filteredEmployees.add(employee);
            }
        }
        return filteredEmployees;
    }
}


//high level class //bad
class EmployeeReport {

    private EmployeeRepository employeeRepository;

    public EmployeeReport(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;

    }
   
    public void countFemaleManagersReport(){
        // Logic to generate report using employeeManager
        System.out.println("Generating female managers report...");
       List<Employee> femaleManagers = employeeRepository.getEmployeesbygenderandposition(Gender.Female, Position.Manager);
              
        System.out.println("Number of female managers: " + femaleManagers.size());
    }
}
public class EmployeeMa{

    public static void main(String[] args) {
        EmployeeManager employeeManager = new EmployeeManager();
        employeeManager.addEmployee(new Employee("John Doe", Gender.Male, Position.Manager));
        employeeManager.addEmployee(new Employee("Jane Smith", Gender.Female, Position.Manager));
        employeeManager.addEmployee(new Employee("Bob Johnson", Gender.Male, Position.Executive));

        EmployeeReport report = new EmployeeReport(employeeManager);
        report.countFemaleManagersReport();
    }
}