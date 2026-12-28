// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 3

public class Payroll {
    private static final double DEFAULT_BONUS_PERCENT = 10;

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total = total + e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, DEFAULT_BONUS_PERCENT);
    }

    // percent is a percentage, so 15 means 15%.
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return String.format("%s worked %.1f hours", e.getName(), hourly.getHoursWorked());
        }
        if (e instanceof CommissionEmployee seller) {
            return String.format("%s sold GHS %.2f", e.getName(), seller.getTotalSales());
        }
        return String.format("%s is on a fixed amount of GHS %.2f", e.getName(), e.calculatePay());
    }
}
