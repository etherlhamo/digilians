package sixthAssigment.q3;

public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public abstract int area();

    public void showArea() {
        System.out.println(name + ": " + area());
    }
}