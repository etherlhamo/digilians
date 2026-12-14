package studysession;

public class arrays {
    public static void main(String[] args) {
//        int [] numbers = new int[5]; // array of 5 places all = 0
//        int [] numbers2 = {1,2,3,4,5}; // 1to 5
//        int  numbers3[]  = new int[5]; // a different style for the first
//        int [] ages = {1,2,3,4,5};
        int [] scores =  {50,60,70,80,90};
        int highest = scores[0];
        int sum = 0;
        for (int i=1;i<scores.length;i++){
            if (scores[i]> highest){
                highest = scores[i];
            }
        }

        for (int i = 0; i<scores.length;i++){
            sum += scores[i];
            }
        int average =  sum / scores.length;
        System.out.println("sum: " + sum);
        System.out.println("average: " + average);
        int target = 90;
        boolean found = false;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == target) {
                System.out.println("found " + target + " at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(target + " was not found in the array.");
        }
        }
    }

