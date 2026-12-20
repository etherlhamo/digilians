package Tasks;

public class Phone {
    int battery;
    String model;
    public void charge(){
        if (battery>=90) {
            System.out.println("cant charge battery is almost full");
        }
        else battery += 10;
    }
    public void showinfo(){
        System.out.println(model + battery + "%");
    }
}
