// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 3

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName()    { return name; }
    public String getStaffId() { return staffId; }

    public double calculatePay() { return monthlySalary; }
    public String getRole()      { return "Salaried"; }

    @Override
    public String toString() {
        // getRole() and calculatePay() are used so each subclass shows its own values
        return String.format(java.util.Locale.US, "%s | %s | %s | GHS %.2f",
                getStaffId(), getName(), getRole(), calculatePay());
    }
}