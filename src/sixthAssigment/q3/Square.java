package sixthAssigment.q3;


public class Square extends Shape {
    private int side;

    public Square(String name, int side) {
        super(name);
        this.side = side;
    }

    @Override
    public int area() {
        return side * side;
    }
}