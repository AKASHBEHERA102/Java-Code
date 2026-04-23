import java.sql.SQLOutput;
import java.util.Scanner;

public class CWH_practice1 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter Your MIL value");
        int Mil=input.nextInt();
        System.out.println("Enter Your ENG value");
        int Eng=input.nextInt();
        System.out.println("Enter Your MATH value");
        int Math=input.nextInt();
        System.out.println("Enter Your SCIENCE value");
        int Sci=input.nextInt();
        System.out.println("Enter Your HIS/GEO value");
        int Soci=input.nextInt();


        int resul=Mil+Eng+Math+Sci+Soci;
        System.out.println("Result is" +resul);
         double avg=resul/5d;
        System.out.println("Average is "+avg);


//        question 2

//        float sub1=input.nextInt();
//        float sub2=input.nextInt();
//        float sub3=input.nextInt();
//        float cgpa=(sub1+sub2+sub3)/30;
//        System.out.println(cgpa);


//        question 3

//        String name="Akash";
//        System.out.println("Welcome "+name+ "to our code");


//        Question 4
//        System.out.println(input.hasNextInt());

    }
}
