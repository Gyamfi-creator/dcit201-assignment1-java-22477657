// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 2: Inheritance

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    // Constructor
    public VipBus(String reg, int capacity,
                  double baseFare, String company,
                  boolean hasWifi) {

        super(reg, capacity, baseFare, company);

        this.hasWifi = hasWifi;
    }

    // Calculate VIP bus fare
    @Override
    public double calculateFare(double km) {

        return 1.5 * super.calculateFare(km);
    }

    // Return VIP bus details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Wi-Fi: "
                + (hasWifi ? "Yes" : "No");
    }
}