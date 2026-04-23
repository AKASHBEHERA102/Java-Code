
class Base{
    int x;
    public  void printMe(){
        System.out.println("Helo Akash");
    }
    public  int getX(){
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }
}
class  derive extends Base{
    int y;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}




public class CWH_34_Inheritance {
    public static void main(String[] args) {
        Base b=new Base();
//        b.getX();
        b.setX(4);
        System.out.println(b.getX());


        derive D=new derive();
        D.setY(18);
        System.out.println(D.getY());

    }
}
