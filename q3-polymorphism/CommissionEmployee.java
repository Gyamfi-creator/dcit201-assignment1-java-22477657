// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 3: Polymorphism

public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate;

    // Constructor
    public CommissionEmployee(String name,
                              String staffId,
                              double baseSalary,
                              double salesTotal,
                              double commissionRate) {

        super(name, staffId, baseSalary);

        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    // Get total sales
    public double getSalesTotal() {
        return salesTotal;
    }

    // Calculate salary and commission
    @Override
    public double calculatePay() {

        return super.calculatePay()
                + salesTotal * commissionRate;
    }

    // Get employee role
    @Override
    public String getRole() {
        return "Commission";
    }
}