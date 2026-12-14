package studysession;

public class loopPractise {
    public static void main(String[] args) {
//        for (int i= 1; i<=4;i++){
//            for (int x = 1; x<=i;x++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        for (int p=1;p<=10;p++){
//            System.out.print(p+ " ");
//            if((p % 2)==0){
//                System.out.print("even ");
//            }
//        }


        System.out.println("5) Count digits:");
        int n = 12345;
        int temp = n;
        int count = 0;
        if (temp == 0) {
            count = 1;
        }
        while (temp != 0) {
            temp = temp / 10;
            count++;
        }
        System.out.println(n + " has " + count + " digits");
    }
}
