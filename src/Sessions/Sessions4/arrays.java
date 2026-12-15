package Sessions.Sessions4;

public class arrays {
    ;

    public static void main(String[] args) {
//        int sum =0;
//        int max = 0;
//        int least = 9999999;
//        int[] num = {10,20,30,40,50,60};
//        for (int i = 0; i<=num.length-1;i++){
//            System.out.println(num[i]);
//            sum += num[i];
//            if ((num[i] > max)){
//                max = num[i];
//
//            }
//            if ((num[i] < least)){
//                least = num[i];
//
//        }
//    }
//        System.out.println("sum " +  );
        int[] arr = new int[6];// 0 0 0 0 0 0
        int first = 10;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = first;
            first += 2;
        }
        for (int i = 10; i <= 20; i++) {
            if (i % 2 == 0) {
                for (int x = 0; x < arr.length; x++) {
                    if (arr[x] == 0) {
                        arr[x] = i;
                        break;
                    }
                }
            }

        }
        for (int s = 0; s <= arr.length - 1; s++) {
            System.out.println(arr[s]);
        }
    }
}










