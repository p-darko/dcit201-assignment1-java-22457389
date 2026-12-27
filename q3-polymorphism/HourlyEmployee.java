// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 3
public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double monthlySalary, double hourlyRate, double hoursWorked){
        super(name, staffId, monthlySalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay(){
        if (this.hoursWorked > 160){
            return (160 * hourlyRate) + ((hoursWorked - 160) * hourlyRate * 1.5);
        }
        return this.hoursWorked * this.hourlyRate;
    }
    @Override
    public String getRole(){
        return "Hourly";
    }
    public double getHoursWorked() {
        return hoursWorked;
    }
}