package thirdassigment;

public class q3 {
    static int totalMinutes(int hours, int minuts){
// i solved it first with extra variable then remembered i can just return the operation
          return (hours *60) + minuts;
      }




    public static void main(String[] args) {
        System.out.println(totalMinutes(1,25));
        System.out.println(totalMinutes(2,10));



    }
}
