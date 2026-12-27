// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 3

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();   // run-time polymorphism
        }
        return total;
    }

    // Overloaded methods (compile-time polymorphism)
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + String.format("%.1f", h.getHoursWorked()) + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + " worth of goods.";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}