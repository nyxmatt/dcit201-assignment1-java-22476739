// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 3

public class HourlyEmployee extends Employee {
    private static final double NORMAL_HOURS = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        // The monthly salary is 0 because hourly staff are paid only for their hours.
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= NORMAL_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double overtimeHours = hoursWorked - NORMAL_HOURS;
        double normalPay = NORMAL_HOURS * hourlyRate;
        double overtimePay = overtimeHours * hourlyRate * OVERTIME_MULTIPLIER;
        return normalPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
