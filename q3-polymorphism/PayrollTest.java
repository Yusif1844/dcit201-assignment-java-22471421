public class PayrollTest {

    private static class Payroll {

        static double totalPayroll(Employee[] employees) {
            double total = 0.0;
            for (Employee employee : employees) {
                total += employee.calculatePay();
            }
            return total;
        }

        static double calculateBonus(Employee employee) {
            return calculateBonus(employee, 10);
        }

        static double calculateBonus(Employee employee, int percentage) {
            return employee.calculatePay() * percentage / 100.0;
        }

        static String describe(Employee employee) {
            return employee.toString();
        }
    }

    public static void main(String[] args) {

        // Create one object of each employee type.
        Employee employee = new HourlyEmployee(
                "John Mensah", "EMP001", 3000.0, 20.0, 150);

        HourlyEmployee hourly = new HourlyEmployee(
                "Mary", "EMP002", 2000.0, 20.0, 170);

        Employee commission = new HourlyEmployee(
                "Peter", "EMP003", 2000.0, 20.0, 150);

        Employee intern = new HourlyEmployee(
                "Sarah", "EMP004", 2000.0, 20.0, 150);

        // Store all employees in an Employee array.
        Employee[] employees = {
                employee, hourly, commission, intern
        };

        // Display each employee's details and pay.
        for (Employee e : employees) {
            System.out.println(e);
            System.out.println("Pay: GHS " + e.calculatePay());
            System.out.println("--------------------------------");
        }

        // Display the total payroll.
        System.out.println("Total Payroll: GHS "
                + Payroll.totalPayroll(employees));

        // Test the 10% bonus method.
        System.out.println("10% Bonus: GHS "
                + Payroll.calculateBonus(employee));

        // Test the bonus method with a custom percentage.
        System.out.println("15% Bonus: GHS "
                + Payroll.calculateBonus(employee, 15));

        // Call Payroll.describe() for every employee.
        for (Employee e : employees) {
            System.out.println(Payroll.describe(e));
        }
    }
}