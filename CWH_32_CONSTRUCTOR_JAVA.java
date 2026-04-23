class MyEmployee{
   int id;
    String name;

    MyEmployee(String myName,int myId){
        id=myId;
        name=myName;
    }


    public  String getName(){
       return name;
    }
    public  void SetName(String n){
        name =n;
    }
    public  int getId(){
        return  id;
    }
    public  void setId(int i){
        id=i;
    }
}

public class CWH_32_CONSTRUCTOR_JAVA {
    public static void main(String[] args) {
      MyEmployee aka=new MyEmployee("akash",45);
        System.out.println(aka.getName());
        System.out.println(aka.getId());


    }
}
