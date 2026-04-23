//question 3
class monkey{
    public void jum(){
        System.out.println("jumping");
    };
   public void  bite(){
       System.out.println("biteing");
   };
}
interface BasiAnimal{
    void sleep();
    void  eat();
}


class human extends monkey implements BasiAnimal{
    public  void  dance(){
        System.out.println("eating food");
    }

    public void singing(){
        System.out.println("sleeping");
    }
  @Override
    public  void sleep(){
        System.out.println("sleeping");
    }
    @Override
    public void eat(){
        System.out.println("eating");
    }
}











// question 1 and 2
//abstract class pen{
//   abstract void write();
//    abstract void refile();
//
//
//}
//class Fountenpen extends pen{
//
//    void write(){
//        System.out.println("write");
//    }
//    void refile(){
//        System.out.println("refile");
//    }
//    void chananginnib(){
//        System.out.println("changing nib");
//    }
//}







public class CWH_46_ABSTARC_AND_INTERFACE_PRACTICE11 {
    public static void main(String[] args) {
        human obj=new human();
        obj.dance();
//    Fountenpen obj=new Fountenpen();
//    obj.refile();

        //question 5 ans
        monkey obj1=new human();
        obj1.bite();
        obj1.jum();

    }
}
