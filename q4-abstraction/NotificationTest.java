// Cudjoe Elliot, 22470939, Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Examination timetable has been published."));
        service.add(new EmailNotification("student@ug.edu.gh", "Please check the faculty notice board."));
        service.add(new PushNotification("tok_device12345", "Your result is ready."));
        service.add(new SmsNotification("123", "This SMS recipient is invalid."));
        service.add(new SmsNotification("0557654321", "This notice is deliberately longer than 160 characters. " +
                "Students should read all academic announcements carefully and submit required forms before the stated deadline. " +
                "Additional details will be shared through official University of Ghana channels."));

        double total = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-30 09:00");

        // try { new Notification("recipient", "message"); } catches compile-time error: Notification is abstract.
    }
}
