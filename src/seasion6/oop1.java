package seasion6;

public class oop1 {
    public static void main(String[] args) {
         Car jeep = new Car();
        jeep.displayinfo();
        jeep.accelerate();
        jeep.brake();


        jeep.brand = "jeep";
        jeep.color = "black";
        jeep.YEAR = "2026";
        jeep.MODEL = "A";
        jeep.speed = 10;

        jeep.displayinfo();
        jeep.accelerate();
        jeep.brake();


        Car chengan = new Car();
        chengan.brand="UNI";
        chengan.speed=10;
        Car avatr = new Car();

    }
}
