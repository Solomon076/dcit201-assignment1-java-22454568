// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 2

public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() { return company; }

    // calculateFare() is deliberately NOT overridden: it uses Vehicle's version.

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}