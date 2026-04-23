public class CWH_26_variable_arguments {
    public static void main(String[] args) {
        System.out.println(sum(3,6,7,9));
        System.out.println(sum(5,8,9,0,12));// arguments passing here
        System.out.println(sum(7));

    }

    static int sum(int x ,int...arr){//here x is complesory
        int sum=0;
        for(int a:arr){
            sum=sum+a;

        }
        return sum;
    }
}
