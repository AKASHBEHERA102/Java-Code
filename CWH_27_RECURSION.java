import java.util.Scanner;

public class CWH_27_RECURSION {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number here");
        int a= input.nextInt();
        int aka=factorial(a);
        System.out.println("Your number factorial is"+aka);
    }
    static int  factorial(int n){
        if(n==0||n==1){
            return 1;
        }
        else{
            return n*factorial(n-1);
        }

    }
}
