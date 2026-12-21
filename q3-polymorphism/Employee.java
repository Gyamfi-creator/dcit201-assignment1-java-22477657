// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 3: Polymorphism

import java.util.Locale;

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId,
                    double monthlySalary) {

        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Get employee name
    public String getName() {
        return name;
    }

    // Get staff ID
    public String getStaffId() {
        return staffId;
    }

    // Calculate monthly pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Get employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee information
    @Override
    public String toString() {

        return String.format(
                Locale.ROOT,
                "%s | %s | %s | GHS %.2f",
                getStaffId(),
                getName(),
                getRole(),
                calculatePay()
        );
    }
}