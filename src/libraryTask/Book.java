package libraryTask;

public class Book {
    String title;
    double price;
    boolean available;
    public Book(String title, double price, boolean available  ){
        this.title = title;
        setprice(price);
        this.available = available;
    }
    public String gettitle( ){
        return this.title;
    }
    public  double getprice( ){
        return this.price;
    }
    public  boolean isavailable(){
        return this.available;
    }
 public void setprice(double price){
        this.price = price;

 }
    public void setTitle(String title){

    }
    public void setAvailable(){

    }
}
