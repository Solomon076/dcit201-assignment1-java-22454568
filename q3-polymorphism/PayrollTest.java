// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kwame Asante", "S001", 4500),
            new HourlyEmployee("Efua Owusu", "S002", 25.0, 180),
            new CommissionEmployee("Yaw Darko", "S003", 2000, 30000, 0.05),
            new Intern("Abena Sarpong", "S004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.printf("Default bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (20%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 20));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}