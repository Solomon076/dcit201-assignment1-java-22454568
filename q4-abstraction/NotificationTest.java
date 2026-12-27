// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMsg = "Registration closes on Friday. ".repeat(7);

        service.add(new SmsNotification("0241234567", "Exam starts at 9am"));
        service.add(new SmsNotification("0201112222", longMsg));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Fee statement ready"));
        service.add(new PushNotification("tok_abcdef123456", "New notice posted"));
        service.add(new SmsNotification("12345", "Hello"));
        service.add(new EmailNotification("kofi.example.com", "Hello"));

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n", total);

        System.out.println("\n--- Scheduling ---");
        service.scheduleAll("2026-10-05 08:00");
    }
}