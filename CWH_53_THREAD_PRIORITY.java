
class myAkash1    extends Thread{
    myAkash1(String name){
        super(name);
        System.out.println(name);
    }
    public  void run(){
        while (true){
            System.out.println("iam Thread"+this.getName());

        }
    }
}





public class CWH_53_THREAD_PRIORITY {
    public static void main(String[] args) {
      myAkash1 obj1=new myAkash1("bikas");
      myAkash1 obj=new myAkash1("akash");
      myAkash1 obj2=new myAkash1("krishna (most important)");
      obj.setPriority(Thread.MAX_PRIORITY);
      obj.start();
      obj1.start();
      obj2.start();
    }
}
