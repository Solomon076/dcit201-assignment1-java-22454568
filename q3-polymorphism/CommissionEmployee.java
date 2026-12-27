// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 3

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;   // e.g. 0.05 for 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() { return salesTotal; }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() { return "Commission"; }
}