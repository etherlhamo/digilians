package sixthAssigment.q2;

public class M {
    public static void main(String[] args) {
        Notification notification = new EmailNotification();
        notification.send();

        notification = new SmsNotification();
        notification.send();
    }
}
