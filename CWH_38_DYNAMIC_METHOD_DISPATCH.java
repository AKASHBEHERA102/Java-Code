class  one{
    public void name(){
        System.out.println("my name is akash");
    }
    public  void kaMa()
    {
        System.out.println("i am a softer engineer");
    }

}
class two extends one{
    public  void name(){
        System.out.println("my name is ajay");
    }
    public  void gfOfAjay(){
        System.out.println("ajay g f is sasmita patra");
    }

}

public class CWH_38_DYNAMIC_METHOD_DISPATCH {
    public static void main(String[] args) {
//        one obj=new one();
//        obj.name();
//        two obj1=new  two();
//        obj1.name();
//        obj.kaMa();

        one obj=new two();//super class reference it can equal with suclasss
        obj.name();
//        two obj1=new one(); sub class referenc not equalt to with superclass
        obj.kaMa();



    }
}
