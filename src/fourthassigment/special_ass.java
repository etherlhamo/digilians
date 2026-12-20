package fourthassigment;
// i printed inside each method either with return or no return to show the outcome just by calling the method
public class special_ass {
    public  void idk (int i,int j){

//print from 1 to 10
        for ( i=i;i<=j;i++){
            System.out.println(i);
//  prints from i to j
        }
    };
    public static void add (int num1,int num2){
        // add 2 nums
        System.out.println( num1 + num2);
    };
    public static double multiply(double num1,double num2){
 //multiply 2 nums
        System.out.println((num1 * num2));
        return  num1 *num2;
    };
    public static boolean even_or_odd (int num){
//even or not
        if (num%2 == 0){
            System.out.println("even");
            return true;
        }
        else System.out.println("odd");
        return false;
    };
    public static double sum(double [] arr ){
// sum of arr elemnts in double
        double sum = 0;
        for (int i =0; i<=arr.length-1;i++){
            sum += arr[i];
        }
        System.out.println(sum);
        return sum;
    };

   public  int long_one(int x,int y) {
       int sum = 0;
       for (x = x; x <= y; x++) {
           if (x%2==0){sum +=x;
       }

   }
       System.out.println(sum);
   return sum;}



    public static void main(String[] args) {
       // first object for the counting from i to j method
         special_ass ok = new special_ass();
         ok.idk(1,10);
        System.out.println();
         add(1,2);
        System.out.println();
         multiply(1,2);
        System.out.println();
        // arr for the array sum method
         double [] arr = {1.5,2.6,7.5};
         sum(arr);
        System.out.println();
         even_or_odd(2);
        System.out.println();
        //object for the sum of even numbers between x and y method
         special_ass last = new special_ass();
         last.long_one(1,20);
    }
}
