package fifthAssigment.q3;

public class Car extends Vehicle {
    private int door;

    Car(String brand, int door) {
        super(brand);
        this.door = door;

    }
@Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + door);
    }
}
