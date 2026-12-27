// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 3
public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double monthlySalary, double baseSalary, double salesTotal, double commissionRate){
        super(name, staffId, monthlySalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + this.salesTotal * this.commissionRate;
    }

    @Override
    public String getRole(){
        return "Commission";
    }
    public double getSalesTotal() {
        return salesTotal;
    }
}
