// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 2: Inheritance

public class IntercityBus extends Vehicle {

    private String company;

    // Constructor
    public IntercityBus(String reg, int capacity,
                        double baseFare, String company) {

        super(reg, capacity, baseFare);

        this.company = company;
    }

    // Get company name
    public String getCompany() {
        return company;
    }

    // Return bus details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Company: " + company;
    }
}