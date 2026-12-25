package sixthAssigment.q2;

public class M {
    static void main() {
        Notification notification = new EmailNotification();
        notification.send();

        notification = new SmsNotification();
        notification.send();
    }
}
