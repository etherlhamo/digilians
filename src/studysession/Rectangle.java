package studysession;

public class Rectangle {
    int width;
    int length;


    public Rectangle(int length, int width) {
        this.width = width;
        this.length = length;
    }

    public int area() {
        return (width * length);
    }

    public int peremter() {
        return ((length + width) * 2);
    }
}
