class a {
    public  int a;
    public int akash() {
        return 4;
    }
    public void meth2() {
        System.out.println("i am method2 of class a");
    }
}
    class  b extends  a{
    @Override
        public void meth2() {
            System.out.println("i am method2 of class b");
        }
        public  void method3(){
            System.out.println("i am method 3 of class b");
        }
    }






public class CWH_37_METHOD_OVERRIDING {
    public static void main(String[] args) {
    a b=new a();
    b a=new b();
        a.meth2();
//        a.method3();
        b.meth2();


    }
}
