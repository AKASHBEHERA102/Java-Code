
interface  MyCamera{
    public void takeSnap();
    public void recVideo();
    private  void greet(){
        System.out.println("good morning");
    }
    default void rec4kvideo(){
        greet();
        System.out.println("recoding 4k video");//it is the using of default methods
    }
}

interface  myWifi{
     String[] getNetworks();
    void connectNetwork(String network);

}
class myCelPhone {
    void calNumber(int number) {
        System.out.println("calling number");
    }

    void piCupCall() {
        System.out.println("connecting");
    }
}

    class mySmartphone extends myCelPhone implements myWifi, MyCamera {
        public void takeSnap() {
            System.out.println("taking Sanp");
        }

        public void recVideo() {
            System.out.println("taking video");
        }

        public String[] getNetworks() {
            System.out.println("geting list of network");
            String[] networklist = {"akash", "bikash", "ajay"};
            return networklist;
        }

        public void connectNetwork(String network) {
            System.out.println("connected to" + network);
        }

    }





public class CHW_43_DEFAULT_METHODS {
    public  static void main(String[] args) {
        mySmartphone obj=new mySmartphone();
        String[] arr=obj.getNetworks();
        for(String item:arr){
            System.out.println(item);
        }
        obj.rec4kvideo();





    }
}
