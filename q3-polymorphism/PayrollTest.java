// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S001", 4500),
            new HourlyEmployee("Yaw Darko", "H001", 25, 170),
            new CommissionEmployee("Efua Asante", "C001", 2000, 15000, 0.05),
            new Intern("Kojo Addo", "I001")
        };

        for (Employee e : staff) {
            System.out.println("Employee: " + e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee yaw = staff[1];
        System.out.printf("Default bonus, 10%% (%s): GHS %.2f%n",
                yaw.getName(), Payroll.calculateBonus(yaw));
        System.out.printf("Chosen bonus, 15%% (%s): GHS %.2f%n",
                yaw.getName(), Payroll.calculateBonus(yaw, 15));

        for (Employee e : staff) {
            System.out.println("Description: " + Payroll.describe(e));
        }

        // Yaw worked overtime, so these two show the normal rate and the 160-hour boundary.
        HourlyEmployee partTime = new HourlyEmployee("Test User", "H002", 25, 100);
        HourlyEmployee fullTime = new HourlyEmployee("Test User", "H003", 25, 160);
        System.out.printf("Hourly pay, 100 hours at 25: GHS %.2f%n", partTime.calculatePay());
        System.out.printf("Hourly pay, 160 hours at 25: GHS %.2f%n", fullTime.calculatePay());

        System.out.println("Name getter: " + yaw.getName());
        System.out.println("Staff ID getter: " + yaw.getStaffId());
    }
}
