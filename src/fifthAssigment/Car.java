package fifthAssigment;

public class Car extends Vehicle {
    int door;

    Car(String brand, int door) {
        super(brand);
        this.door = door;

    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + door);
    }
}
