package sixthAssigment.q4;



public class M implements Switchable{
    static void main() {
        Switchable television = new Television();
        Fan fan = new Fan();

        television.turnOn();
        fan.turnOn();
    }

    @Override
    public void turnOn() {

    }
}
