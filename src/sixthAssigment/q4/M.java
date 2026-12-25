package sixthAssigment.q4;

import sixthAssigment.q3.Rectangle;
import sixthAssigment.q3.Shape;
import sixthAssigment.q3.Square;

public class M implements Switchable{
    static void main() {
        Switchable television = new Television();
        Switchable fan = new Fan();

        television.turnOn();
        fan.turnOn();
    }
}
