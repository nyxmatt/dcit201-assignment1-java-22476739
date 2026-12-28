// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 3

public class CommissionEmployee extends Employee {
    private double totalSales;
    private double commissionRate;

    // commissionRate is a fraction, so 0.05 means 5%.
    public CommissionEmployee(String name, String staffId, double baseSalary,
            double totalSales, double commissionRate) {
        super(name, staffId, baseSalary);
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    public double getTotalSales() {
        return totalSales;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + totalSales * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
