class myThreadRunnable implements Runnable{
    public void run(){
        for(int i=1;i<50;i++) {
            System.out.println("im a thread1");
        }
    }
}
class myThreadRunnable2 implements Runnable{

    public void run(){
        for(int i=1;i<50;i++) {
            System.out.println("im a thread2");
        }
    }
}



public class CWH_51_RUNABLE_JAVA {
    public static void main(String[] args) {
     myThreadRunnable t1=new myThreadRunnable();
     Thread a1=new Thread(t1);
     myThreadRunnable2 t2=new myThreadRunnable2();
     Thread a2=new Thread(t2);
     a1.start();
     a2.start();
    }
}
