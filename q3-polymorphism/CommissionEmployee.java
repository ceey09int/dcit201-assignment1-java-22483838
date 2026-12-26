// Name: Christian Amponsah
// Student ID: 22483838
// Question: 3 - Polymorphism

public class CommissionEmployee extends Employee {

    private double baseSalary;
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId,
                              double baseSalary, double salesTotal,
                              double commissionRate) {

        super(name, staffId, baseSalary);

        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
