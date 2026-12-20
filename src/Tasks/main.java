package Tasks;

public class main {
    public static void main(String[] args) {
        Phone x = new Phone();
        Phone y = new Phone();
        x.battery =40;
        x.model = "nokia ";
        y.model="samsung ";
        y.battery=95;

        y.charge();
        x.charge();
        y.showinfo();
        x.showinfo();
        y.charge();
        y.charge();
        y.showinfo();
    }
}
