// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Lebron James", "MMC-2022", 5000.0),
            new HourlyEmployee("Elon Musk", "MMC-2021", 0, 25.0, 170),
            new CommissionEmployee("The Goat NF", "MMC-2023", 3000.0, 3000.0, 20000.0, 0.05),
            new Intern("Martin Luther", "MMC-2024")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: " + Payroll.totalPayroll(staff));
        System.out.println("Bonus (10%): " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus (15%): " + Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
