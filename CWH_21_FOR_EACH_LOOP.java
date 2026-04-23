import java.util.Scanner;

public class CWH_21_FOR_EACH_LOOP {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        int []akash={};
        int n=input.nextInt();
        akash=new int[n];
        System.out.println(akash.length);
        for(int element:akash) {
            System.out.println(element);
        }
    }
}
