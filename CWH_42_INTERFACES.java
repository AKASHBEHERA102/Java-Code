

interface  byCycle{
    int a=45;
    void applyBreak(int decrement);
    void speedup(int increment);
}
class avonCycle implements  byCycle{
//    int a=3;
   public void blowHorn(){
        System.out.println("horn is ringing");
    }
   public void applyBreak(int decrement){
        System.out.println("Applying break");
    }
    public void speedup(int increment){
        System.out.println("Applying speed ");
    }
}




public class CWH_42_INTERFACES {
    public static void main(String[] args) {
  avonCycle cycle=new avonCycle();
   cycle.applyBreak(2);
   //you can create properties in interfaces
        System.out.println(cycle.a);
        // you can modify the properties in interfaces as they

    }
}
