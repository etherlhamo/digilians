package fifthAssigment.q3;

public class Car extends Vehicle {
    private int doors;

    Car(String brand, int door) {
        super(brand);
        this.doors = door;

    }
@Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors);
    }
}
