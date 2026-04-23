import java.util.Random;
import java.util.Scanner;

class game{

   public int number;
   public int noofgasse;
   public  int inputnumber;

    public int getNoofgasse() {
        return noofgasse;
    }


     game(){
         Random rand=new Random();
       this.number= rand.nextInt(100);
    }
    public void userinput(){
        System.out.println("guess the number");
        Scanner input=new Scanner(System.in);
        inputnumber= input.nextInt();

    }



  public   boolean iscorrectnumber(){
      System.out.println("yes the your gess number is this and correct"+number);
        if(inputnumber==number){
            return true;
        } else if (inputnumber<number) {
            System.out.println("To less");
        } else if (inputnumber>number) {
            System.out.println("to high");
        }
      return  false;
    }

    public void setNoofgasse(int noofgasse) {
        this.noofgasse = noofgasse;
    }
}



public class CWH_39_Exercise3 {
    public static void main(String[] args) {
        boolean b=false;
        game g=new game();
        while (!b) {
            g.userinput();
            b = g.iscorrectnumber();
            System.out.println(b);
        }
    }
}
