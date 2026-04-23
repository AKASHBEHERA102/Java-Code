import java.util.Scanner;

public class CWH_24_METHODS {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int a = 10;
        int b = 9;

//        int c=logic(a,b);
     CWH_24_METHODS obj=new CWH_24_METHODS();
     int c= obj.logic(a,b);


        System.out.println(c);
    }
      int logic(int x,int y){
        int z;
        if(x>y){
            z=x+y;
        }
        else {
            z=x*y;
        }
        return z;
    }
}
