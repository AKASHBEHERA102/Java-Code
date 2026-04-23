import java.util.Scanner;

public class CWH_14_Conditionalstm {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int age=input.nextInt();
        if(age>=18){
            System.out.println("you are eligible for vot");
        }
        else {
            System.out.println("sorry you are not eeligible for vot");
        }
        while (age>18){
            System.out.println("you are eligble for vote");
         }

    }
}
