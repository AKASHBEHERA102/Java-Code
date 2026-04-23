

class myThread1 extends Thread{
    int i;
    public  void run(){
        while (i<10) {
            i++;
            System.out.println("thread 1 is running");
        }
    }
}
class myThread2 extends Thread{
    public  void run(){
         int i = 0;
        while (i<10) {
          i++;
            System.out.println("thread 2 is running");
        }
    }
}



public class CWH_50_MULTITHREADING {
    public static void main(String[] args) {
     myThread1 obj=new myThread1();
     myThread2 obj1=new myThread2();
     obj.start();
     obj1.start();
    }
}
