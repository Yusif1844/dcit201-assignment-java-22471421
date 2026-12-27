public class Intern extends Employee {

    public Intern(String name, String staffId) {

        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public double calculatePay() {
        return 1200.0;
    }
}