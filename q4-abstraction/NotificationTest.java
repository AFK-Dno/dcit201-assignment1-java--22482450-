// Name: Afadu Francis Kwabena
// Student Id: 22482450
//Question number: 4

public class NotificationTest {
    private static void heading(String title) {
        System.out.println("\n========== " + title + " ==========");
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to Room 2."));
        service.add(new SmsNotification("0209876543", "Reminder: exams begin soon. ".repeat(7)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new EmailNotification("wrong.address", "Hello"));
        service.add(new PushNotification("tok_abc12345", "Assignment 1 is due."));

        heading("SENDING NOTIFICATIONS");
        double total = service.sendAll();

        heading("TOTAL COST");
        System.out.printf("GHS %.2f%n", total);

        heading("SCHEDULING (SMS and email only)");
        service.scheduleAll("2027-01-15 09:00");
    }
}