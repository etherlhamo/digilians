package fifthAssigment.q3;

public class Bicycle extends Vehicle {
     private int  gears;

    public Bicycle(String brand, int gears) {
        super(brand);
        this.gears = gears;
    }
@Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Gears: " + gears);

    }
}
