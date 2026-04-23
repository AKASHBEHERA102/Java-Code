
class employ{
    int id;
    int salary;
    String name;

    public  void    PrintDetails(){
        System.out.println("my id is"+id);
        System.out.println("my name is"+name);
    }
    public  int getSalary(){
        return salary;
    }
        }

public class CWH_29_OOPS { //important topic in java

    public static void main(String[] args) {//coustome class in java
        employ akash=new employ();
        employ bikash=new employ();
        //seting atributes
        akash.id=12;
        akash.name="akash";
        akash.salary=12;
        bikash.id=15;
        bikash.salary=23;
        bikash.name="bikash";
        akash.PrintDetails();
        bikash.PrintDetails();
        int salary= akash.getSalary();
//        int salary= bikash.getSalary();
        System.out.println(salary);
//        System.out.println(salary);


        //printing Atributes
//        System.out.println(akash.id);
//        System.out.println(akash.name);

    }
}
