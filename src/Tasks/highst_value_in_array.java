package Tasks;
import java.util.Scanner;
// make user inter 9 numbers
public class highst_value_in_array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number of rows(must be greater than 0)");
        int num_of_rows = input.nextInt();

        System.out.println("enter the number of colm(must be greater than 0)");
        int num_of_colums = input.nextInt();

        int [][] matrix = new int [num_of_rows][num_of_colums];
        for (int i =0;i<=matrix.length-1;i++){
            for (int j = 0;j<=matrix.length-1;j++){
                System.out.println("enter the num at index " + i+ " as row "+" the num in the inx j "+ j+" as colm" );
             matrix[i][j] = input.nextInt();
            }
        }
int sum =0;
int max = 0;
int least = 99999999;
        for (int i =0;i<=matrix.length-1;i++){
            for (int j = 0;j<=matrix.length-1;j++){
                if ((matrix[i][j]) > max){
                    max = matrix[i][j];
                }
                if ((matrix[i][j]) < least){
                    least = matrix[i][j];
                }
                sum += matrix[i][j];
            }
        }
        System.out.println("highest num = "+ max+" lowest num = " + least+ " the sum of all nums = "+sum );
}
    }

