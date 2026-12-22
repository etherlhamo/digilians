package inhertance;

public class Main {
    static void main() {
        dog rex = new dog();
        cat mesho = new cat();

        rex.age = 3;
        mesho.age = 4;

        rex.sleep();
        rex.walk();
        rex.name = "rex";
        mesho.name = "mewsho";
        mesho.sleep();
        mesho.walk();
    }
}
