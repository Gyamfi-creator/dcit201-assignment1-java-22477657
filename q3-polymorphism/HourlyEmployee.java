// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    // Constructor
    public HourlyEmployee(String name, String staffId,
                          double hourlyRate,
                          double hoursWorked) {

        super(name, staffId, 0.0);

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Get hours worked
    public double getHoursWorked() {
        return hoursWorked;
    }

    // Calculate normal pay and overtime
    @Override
    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }

        return 160 * hourlyRate
                + (hoursWorked - 160)
                * hourlyRate * 1.5;
    }

    // Get employee role
    @Override
    public String getRole() {
        return "Hourly";
    }
}