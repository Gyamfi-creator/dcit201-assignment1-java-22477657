// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 2: Inheritance

public class Trotro extends Vehicle {

    private String route;

    // Constructor
    public Trotro(String reg, int capacity,
                  double baseFare, String route) {

        super(reg, capacity, baseFare);

        this.route = route;
    }

    // Calculate trotro fare
    @Override
    public double calculateFare(double km) {

        return baseFare + 0.80 * km;
    }

    // Return trotro details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Route: " + route;
    }
}