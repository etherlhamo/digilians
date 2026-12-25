package sixthAssigment.q3;

public class M {
    public static void main(String[] args) {
        Shape square = new Square("Square", 4);
        Shape rectangle = new Rectangle("Rectangle", 5, 3);

        square.showArea();
        rectangle.showArea();
    }
}
