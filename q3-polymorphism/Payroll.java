// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + ".";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
    
}
