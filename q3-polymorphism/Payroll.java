public class Payroll {

    public static double totalPayroll(Employee[] employees) {
        double total = 0;

        for (Employee e : employees) {
            total += e.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee) {
            // Include the hours worked.
        }
        else if (e.getClass().getSimpleName().equals("Intern")) {
            return "Intern: Fixed stipend of GHS 1200";
        }
        else {
            return "Salaried Employee";
        }

        return "";
    }
}
