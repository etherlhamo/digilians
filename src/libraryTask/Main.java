package libraryTask;

public class Main {
    static void main() {
        Book Javabasics = new Book("java basics",120,true);
        Book softwaretesting = new Book("software testing",150,true);
        Javabasics.borrowbook();
        Javabasics.borrowbook();
        softwaretesting.borrowbook();
        Javabasics.returnbook();
        Javabasics.returnbook();
        Javabasics.display();
        softwaretesting.display();

    }
}
