package fifthAssigment;

public class Bicycle extends Vehicle {
    int gears;

    public Bicycle(String brand, int gears) {
        super(brand);
        this.gears = gears;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Gears: " + gears);

    }
}
