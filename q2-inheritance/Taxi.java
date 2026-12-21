// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 2: Inheritance

public class Taxi extends Vehicle {

    private boolean airConditioned;

    // Constructor
    public Taxi(String reg, double baseFare,
                boolean airConditioned) {

        super(reg, 4, baseFare);

        this.airConditioned = airConditioned;
    }

    // Calculate taxi fare
    @Override
    public double calculateFare(double km) {

        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare *= 1.20;
        }

        return fare;
    }

    // Return taxi details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | A/C: "
                + (airConditioned ? "Yes" : "No");
    }
}