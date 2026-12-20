package seasion6;

public class Car {
    int speed;
    String brand;
    String MODEL;
    String YEAR;
    String color;

    public void accelerate(){
        System.out.println("car is accelerating " + (speed+10));
    }
    public void  brake(){       System.out.println("car is braking  " + (speed-10));


    }
    public void displayinfo(){
        System.out.println("Car color " + color);
        System.out.println("Car model " + MODEL);
        System.out.println("Car year " + YEAR);
        System.out.println("Car speed " + speed);
        System.out.println("Car brand " + brand);



    }
}
