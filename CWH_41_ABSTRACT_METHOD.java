
abstract class parent{
    parent(){
        System.out.println("mai base 2 ka constructor");
    }
public  void sayHello(){
    System.out.println("helo");
}
abstract public void greet();
   abstract public void gree1();

}

class  child extends parent{
    @Override
    public  void greet(){
        System.out.println("good morning");
    }

    @Override
    public void gree1() {
        System.out.println("god afternon");
    }


    abstract class child2 extends parent{
        public void th(){
            System.out.println("im good");

        }

}


}

public class CWH_41_ABSTRACT_METHOD {
    public static void main(String[] args) {
         child obj=new child();




    }
}
