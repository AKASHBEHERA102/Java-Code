import java.util.Scanner;

public class CWH_15_SWITCH_CASE {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter Your age");
        int age=input.nextInt();
        switch (age){
            case 18:
                System.out.println("you are eligible for vot");
            break;
            case 21:
                System.out.println("you are uper age adult");
         break;

            case 68:
                System.out.println("you are get to retired");
          break;
            default:
                System.out.println();
        }
    }
}
