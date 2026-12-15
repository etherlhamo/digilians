package Sessions5;

public class twodarray {
    public static void main(String[] args) {
        int[][] matrix =  {{10,20,30},{40,50,60},{70,80,90}};
        for(int i=0;i<=matrix.length-1;i++){

            System.out.println();
            for (int j=0;j<=matrix.length-1;j++){
                System.out.print(matrix[i][j] + " ");
            }
        }
    }
}
