// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 3: Polymorphism

import java.util.Locale;

public class PayrollTest {

    public static void main(String[] args) {

        // Create different employee objects
        Employee[] staff = {

            new Employee(
                "Ama Mensah", "EMP001", 3500.0
            ),

            new HourlyEmployee(
                "Kofi Asare", "EMP002", 25.0, 180.0
            ),

            new CommissionEmployee(
                "Akosua Boateng", "EMP003",
                2000.0, 10000.0, 0.08
            ),

            new Intern(
                "Kwame Owusu", "EMP004"
            )
        };

        // Print all employees
        for (Employee e : staff) {
            System.out.println(e);
        }

        // Print total payroll
        System.out.printf(
                Locale.ROOT,
                "%nTotal payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff)
        );

        // Print default bonus
        System.out.printf(
                Locale.ROOT,
                "Default bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0])
        );

        // Print custom bonus
        System.out.printf(
                Locale.ROOT,
                "Custom bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15.0)
        );

        // Describe all employees
        System.out.println("\nStaff descriptions:");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}