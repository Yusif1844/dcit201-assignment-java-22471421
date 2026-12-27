
    public class CommissionEmployee extends Employee {

        private double monthlySalary;
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId,
                              double monthlySalary,
                              double salesTotal, double commissionRate) {

        super(name, staffId, monthlySalary);

        this.monthlySalary = monthlySalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return monthlySalary + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}