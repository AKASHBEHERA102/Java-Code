
class akash{
    String song;
    int n;
    public  void Dancing(String song ){
//        System.out.println("akkash dancing");
        this.song=song;
        System.out.println(song);
    }
    public void singing(String name ,int n){
        System.out.println("singing"+n);

    }
    public void  art(int n){
        this.n=n;
        System.out.println(n);
    }
}
class ajay extends akash{
    @Override
    public void art(int n) {
        super.art(n);
        System.out.println("im not dancing"+n);
    }
}




public class CWH_45_POLYMORPHISM {
    public static void main(String[] args) {
//       akash a=new akash();
//         a.art(3);
//         a.Dancing("radhe");
//         a.singing("ulala",3);

        ajay obj=new ajay();
        obj.Dancing("dhoom");
//        obj.Dancing("ribanfita");

    }
}
