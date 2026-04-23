class ekClass{

    int a;

    public  int getA(){
        return a;
    }

    public  int returnon(){
        return 1;
    }
    ekClass (int a){
        this.a=a;
    }
}
class doClass extends ekClass{
    doClass(int c){
        super(c);
        System.out.println("main ek constructor hnu");
    }
}




public class CWH_36_THIS_SUPER_KEYWORD {
    public static void main(String[] args) {
        ekClass a=new ekClass(5);
        System.out.println(a.getA());
         doClass d=new doClass(67);
        System.out.println(d.getA());


    }
}
