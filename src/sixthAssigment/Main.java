package sixthAssigment;

public class Main {
    public static void main(String[] args) {
        OrderCalculator calculator = new OrderCalculator();

        System.out.println(calculator.total(50, 3));
        System.out.println(calculator.total(50, 3, 20));


        // end of q1



        Notification notification = new EmailNotification();
        notification.send();

        notification = new SmsNotification();
        notification.send();

        //////end of q2


        Shape square = new Square("Square", 4);
        Shape rectangle = new Rectangle("Rectangle", 5, 3);

        square.showArea();
        rectangle.showArea();


        ///// end of q3
        Switchable television = new Television();
        Switchable fan = new Fan();

        television.turnOn();
        fan.turnOn();

    }


    }








