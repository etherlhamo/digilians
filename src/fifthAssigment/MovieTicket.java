package fifthAssigment;

public class MovieTicket {
    String movieName;
    int ticketPrice;
    int quantity;


    MovieTicket(String movieName, int ticketPrice, int quantity) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.quantity = quantity;

    }

    public int calculateTotal() {
        return ticketPrice * quantity;
    }

    public void displayInfo() {
        // can also do this   int result = calculateTotal(ticketPrice,quantity);
        System.out.println(movieName + ": " + calculateTotal() + " EGP");
    }
}
