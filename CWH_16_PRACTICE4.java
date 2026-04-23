import java.util.Scanner;

public class CWH_16_PRACTICE4 {
    public static void main(String[] args) {

        Scanner input =new Scanner(System.in);
//     int a=10;
//        if (a==11) {
//            System.out.println("im 11");
//        }
//     else {
//            System.out.println("im not 11");
//        }

//        question 2
//        System.out.println("enter your result");
//
//        System.out.println("enter yur mil mark");
//        int m=input.nextInt();
//        System.out.println("enter your eng mark");
//        int e=input.nextInt();
//        System.out.println("enter your math mark");
//        int ma=input.nextInt();
//        int mark=m+e+ma;
//        System.out.println("your result is"+mark);
//        float avg=mark/3;
//        System.out.println("avg result is"+avg);
//         if(avg>=40&& m>33&&e>33&&ma>33){
//             System.out.println("you are pass");
//         }
//         else{
//             System.out.println("you are fail");
//         }

//
//
//question 3
//        System.out.println("enter your salaery");
//        int salary=input.nextInt();
//        if(salary<250000){
//            System.out.println("no taxe of your salary");
//        }
//        else if(salary>=250000&&salary<=500000){
//            int taxe=salary/100*5;
//            System.out.println("your taxe is"+taxe);
//        } else if (salary>500000&&salary<=1000000) {
//            int taxe=salary/100*20;
//            System.out.println("your taxe is"+taxe);
//        } else if (salary>1000000) {
//            int taxe=salary/100*30;
//            System.out.println("your taxe is "+taxe );
//
//        }





//        question 4
//        useing switchcase
        System.out.println("enter your number get your day");
        int day=input.nextInt();
        switch (day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;


        }



    }
}
