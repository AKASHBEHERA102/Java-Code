class myNewThread1 extends Thread{
    public void run() {
        while (true) {
            System.out.println("akash kumar");
        }
    }
}
class myNewThread2 extends Thread{
    public void run() {
            while (true) {
                try {
                   sleep(200);
                    System.out.println("thank you");
                }
              catch (Exception e){
                  System.out.println(e);
              }

            }

        }
    }


    public class CWH_54_THREAD_METHOD {
        public void main(String[] args) {
            myNewThread2 obj = new myNewThread2();
            myNewThread1 obj1 = new myNewThread1();
            System.out.println(obj1.getState());
            System.out.println(obj.getState());
       obj.start();
       obj1.start();

        }
    }



