// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 3: Polymorphism

public class Intern extends Employee {

    // Constructor
    public Intern(String name, String staffId) {

        super(name, staffId, 1200.0);
    }

    // Get employee role
    @Override
    public String getRole() {
        return "Intern";
    }
}