class base1 {
  base1(){
      System.out.println("im constructor");
  }
  base1(int x){
      System.out.println("im a overloaded constructor"+x);
  }
    int x;
    public int getX(){
        return x;
    }
    public  void setX(int x){
        this.x=x;
    }
}
class  derive1 extends base1 {
    int y;

    derive1() {
        System.out.println("welcome here");
    }

    derive1(int x, int y) {
        super(x);
        System.out.println("im over loaded constructor" + y);
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}

class  childofdrive extends derive1{
    int z;
    childofdrive(){
    }
    childofdrive(int x ,int y, int z){
        super(x,y);
        System.out.println("i am an overloaded constructor"+z);

    }
}









public class CWH_35_CONSTRUCTOR_INHERITANCE {
    public static void main(String[] args){

//     childofdrive cd =new childofdrive();
    childofdrive b=new childofdrive(12,34,56);

//
//        derive1 bik=new derive1();
//        derive1 bik=new derive1(12,34);
//        base1 aka=new base1();
//        base1 akash =new base1(12);

}
}
