import java.util.Random;
import java.util.Scanner;

public class CWH_31_PRACTICE9 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter your choice");
        System.out.println("0 for stone,1 for paper,2 for scisor");
        int user=input.nextInt();

        Random random=new Random();
        int computer=random.nextInt();

        if(user==computer){
            System.out.println("Draw");
        }
        else if(user==0&&computer==2||user==1&&computer==0||user==2&&computer==1){
            System.out.println("you win");
        }
        else {
            System.out.println("compute win");
        }

    }
}
