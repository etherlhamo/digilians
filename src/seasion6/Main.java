package seasion6;

import studysession.Rectangle;


public class Main {
    public static void main(String[] args) {
        Rectangle H = new Rectangle(10, 20);
        Rectangle G = new Rectangle(30, 50);

        System.out.println(H.area());
        System.out.println(H.peremter());
        System.out.println(G.area());
        System.out.println(G.peremter());
    }
}
