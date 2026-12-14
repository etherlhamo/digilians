package Sessions;

public class controlflow {
    public static void main(String[] args) {
        int score = 90;
        if (score > 90) {
            System.out.println("grade = A" );
        } else if (score > 80) {
            System.out.println("grade = B");
        } else if (score > 70) {
            System.out.println("grade = C");
        }
        else if(score >= 0 && score < 100) {
            System.out.println("fail");
        }
        else {
            System.out.println("invalid score");
        }
    }
}

//11 then 12 then 14
// 5 then 6 then 8 then 9 then 9