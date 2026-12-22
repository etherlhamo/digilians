package libraryTask;

public class Book {
     private String title;
     private double price;
     private boolean available;


    public Book(String title, int price, boolean available) {
        setname(title);
        setPrice(price);
        this.available = available;
    }

    private String gettitle() {
        return this.title;
    }

    private double getprice() {
        return this.price;
    }

    private boolean isavailable() {
        return this.available;
    }

    private  void  setPrice(int price){
        if (price<0){
            System.out.println("price cant be negative");

        }
        else {this.price = price;}
    }
    private  void  setname(String title){
        if (title.isEmpty()){
            System.out.println("must contain title");

        }
        else {this.title = title;}
    }




    public void borrowbook(){
        if (this.available == true){
            this.available = false;
            System.out.println(this.title + " is  borrowed");

        }
        else System.out.println("already borrowed");
    }
    public void returnbook(){
        if (this.available == false){
           this.available = true;
            System.out.println("book returned");
        }
        else {
            System.out.println("book is already available");

        }
    }
    public void display(){

        if (this.available){
            System.out.println("book is available "+"name is "+ this.title+  " price = "+this.price + "EGP" + " ");
        }
        else System.out.println("book isn't available " +"name is "+ this.title+  " price = "+this.price + "EGP" + " " );
    }
}