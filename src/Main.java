//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("Naman", 01, 70000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Aradhna", 02, 80, 300);

//        add employees to the arraylist
        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee((emp2));

//        displaying and removing employees before and after
        System.out.println("intial employee details");
        payrollSystem.displayEmployees();
        System.out.println("removing employees");
        payrollSystem.removeEmployee(02);
        System.out.println("employee details after removing");
        payrollSystem.displayEmployees();
        }
    }
