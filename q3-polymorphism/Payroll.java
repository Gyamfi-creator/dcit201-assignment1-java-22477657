// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 3: Polymorphism

import java.util.Locale;

public class Payroll {

    // Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0.0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    // Default bonus of 10%
    public static double calculateBonus(Employee e) {

        return calculateBonus(e, 10.0);
    }

    // Custom bonus percentage
    public static double calculateBonus(Employee e,
                                        double percent) {

        return e.calculatePay() * percent / 100.0;
    }

    // Describe employee using pattern matching
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {

            return String.format(
                    Locale.ROOT,
                    "%s worked %.1f hours.",
                    e.getName(),
                    hourly.getHoursWorked()
            );

        } else if (e instanceof CommissionEmployee commission) {

            return String.format(
                    Locale.ROOT,
                    "%s sold GHS %.2f.",
                    e.getName(),
                    commission.getSalesTotal()
            );
        }

        return e.getName() + " is paid a fixed amount.";
    }
}