import java.util.*;
import java.util.function.Function;

public class main2 {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Farid", "Guliyev", 1200));
        employees.add(new Employee("Ali", "Mammadov", 900));
        employees.add(new Employee("Nigar", "Aliyeva", 1500));

        // Lambda: format card
        Function<Employee, String> formatCard =
                e -> "Name: " + e.getLastName() + ", " + e.getFirstName()
                        + " - Salary: $" + e.getSalary();

        // Method reference: salary picker
        Function<Employee, Double> salaryPicker = Employee::getSalary;

        // Iterate and print
        for (Employee e : employees) {
            System.out.println(formatCard.apply(e));
            System.out.println("Salary only: $" + salaryPicker.apply(e));
            System.out.println("------");
        }
    }
}