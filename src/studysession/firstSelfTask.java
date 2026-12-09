package studysession;

public class firstSelfTask {
    public static void main(String[] args) {
        int num = 1234;
        int d1 = num%10;
        num = num/10;
        int d2 = num%10;
        num /= 10;
        int d3= num %10;
        num = num / 10;
        int d4 = num%10;
        System.out.println(d2 + " "+ d3 + "= " + (d2*d3));
    }
}
