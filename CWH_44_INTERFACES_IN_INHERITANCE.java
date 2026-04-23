interface sampleInterfaces{
    void math1();
            void math2();
}

interface childSample extends sampleInterfaces{
    void math3();
    void  math4();
}
class MySample implements childSample{
  public   void math1(){
        System.out.println();
    }
   public void math2(){

    }
    public void math3(){

    }
    public void math4(){

    }

}



public class CWH_44_INTERFACES_IN_INHERITANCE {
    public static void main(String[] args) {

    }
}
