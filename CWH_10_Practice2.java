import java.util.Scanner;

public class CWH_10_Practice2 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
//        float a=7/4f * 9/2f;
//        System.out.println(a);
//question 2
//     char grade='B';
//     grade= (char)(grade+8);
//        System.out.println(grade);
//
//
//        grade=(char)(grade-8);
//        System.out.println(grade);


//        question 3;
        System.out.println("enter v value");
         int v=input.nextInt();
        System.out.println("enter u value");
         int u=input.nextInt();
        System.out.println("enter a value");
         int a=input.nextInt();
        System.out.println("enter s value");
         int s=input.nextInt();
        System.out.println("your result is");
         int z=v*v-u*u/2*a*s;
        System.out.println(z);


    }
}
