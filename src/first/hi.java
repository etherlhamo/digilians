package first;
public class hi {
    public static void main(String[] args) {

//        String store_id = "0017";
//        int stock = 40;
//        char shelf = 'B';
//        int sold_amount = 5;
//        double weight = 1.25;
//        boolean ready_for_shipping = false;
//        System.out.println("store: " + store_id +" "+ (stock-sold_amount) + " units available at Shelf " + shelf + " weight: "+ weight + ",kg ready for shipping: "+ ready_for_shipping );
//        int devices_num = 29;
//        int boxes = 6;
//        int remaining_devices = devices_num % boxes;
//        int full_boxes = (devices_num - remaining_devices) / boxes;
//        System.out.println("the number of remaining devices is "+remaining_devices);
//        System.out.println("the number of full boxes is " +full_boxes);
            int fulldevics = 29;
          int boxcapacity = 6;
            int full_boxes = fulldevics / boxcapacity;
            int remaining_devices = fulldevics % boxcapacity;
        System.out.println( full_boxes + remaining_devices);

    }
}
