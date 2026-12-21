// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 2: Inheritance

import java.util.Locale;

public class VehicleTest {

    public static void main(String[] args) {

        // Create an array of vehicles
        Vehicle[] vehicles = {

            new Trotro(
                "GR-1234-24", 15, 5.0,
                "Madina - Circle"
            ),

            new Taxi(
                "GT-2345-24", 10.0, true
            ),

            new IntercityBus(
                "AS-3456-24", 45, 20.0,
                "Intercity Express"
            ),

            new VipBus(
                "GR-4567-24", 40, 30.0,
                "VIP Express", true
            )
        };

        double km = 20.0;

        // Display details and fare for each vehicle
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                Locale.ROOT,
                "Fare for %.0f km: GHS %.2f%n%n",
                km,
                vehicle.calculateFare(km)
            );
        }
    }
}