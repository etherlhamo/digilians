package sixthAssigment.q4;



public class M implements Switchable{
    public static void main(String[] args) {
        Switchable television = new Television();
        Fan fan = new Fan();

        television.turnOn();
        fan.turnOn();
    }

    @Override
    public void turnOn() {

    }
}
