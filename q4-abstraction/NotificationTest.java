// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "DCIT 201 lecture moved to 10am."));
        service.add(new SmsNotification("0559876543", "Reminder: Remember to plan the dinner with the family on the 12th of January 2027. It is very important and must be treated so"));
        service.add(new EmailNotification("pboama-darko@ug.edu.gh", "Today's class has been moved to NNB2."));
        service.add(new PushNotification("tok_yawbabone", "Assignment due tomorrow"));
        service.add(new SmsNotification("12345", "Remember to meet with the lecturer"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        service.scheduleAll("2026-12-28 08:00");
    }
}

