import java.util.Arrays;
//import java.util.Scanner;
//
//public class CWH_23_Practice5 {
//    public static void main(String[] args) {
//        Scanner input=new Scanner(System.in);


        //         int size= input.nextInt();
//         float[]sum=new float[size];
//        System.out.println("enter your five element");
//        System.out.println(sum);

//        float[]num={23.5f,56.8f,78.9f,9.0f,45.8f};
//        System.out.println(num.length);
//        float sum=0;
//        for(float element:num){
//            sum=sum+element;
//
//
//        }
//        System.out.println("your sum is "+sum);





//      problem2num
//        searching element is in arry or not
//        int[]num={12,34,56,78,90,23,32,54,76,87,89,100};
//        System.out.println("enter your number");
//        int akash= input.nextInt();
//         for(int element:num){
//             if(akash==element){
//                 System.out.println("your num is in array");
//                 break;
//             }
//             else{
//                 System.out.println("sory your no is not in Aarry");
//             }
//
//         }


//
//        int[]akash={23,45,67,89,98,76,65,54};
//        System.out.println("enter your number");
//        int num= input.nextInt();
//        boolean isarry=false;
//        for(int element:akash){
//            if(num==element){
//                isarry=true;
//                break;
//            }
//
//        }
//        if(isarry){
//            System.out.println("your number is in array");
//        }
//        else {
//            System.out.println("sorry your num is not in arry ");
//        }





////        problem3;
////
//      int[]phy={78,89,90,56,78,90};
//        float avg=0;
//      for(int element:phy){
//          avg=avg+element;
//
//      }
//        System.out.println(+avg/ phy.length);
//
//problem 4
//        int[][]matrix={{23, 45, 67} , {34, 56, 78}};
//        int[][]matrix2={{34, 90, 98} , {87, 76, 65}};
//        int[][]result={{0, 0, 0} , {0, 0, 0}};
//        for(int i=0;i<matrix.length;i++){  //row no of times
//            for(int j=0;j<matrix[i].length;j++){ //coulmn no of times
//                System.out.format("seting value i=%d and j=%d\n",i,j);
//                result[i][j]=matrix[i][j]+matrix2[i][j];
//            }
//        }
//        for(int i=0;i<matrix.length;i++){
//            for(int j=0;j<matrix[i].length;j++){
////                System.out.print(matrix[i][j]+" ");
////                System.out.print(matrix2[i][j]+" ");
//                System.out.print(result[i][j]+" ");
//                result[i][j]=matrix[i][j]+matrix2[i][j];
//            }
//            System.out.println(" ");
//        }






//        problem 5

//        array revese karna he
//        int[]akash={1,2,3,4,5,6,7};
//        int l=akash.length;
//
//         int n= Math.floorDiv(l,2);
//            int temp;
//          for(int i=0;i<n;i++){
//              temp=akash[i];
//              akash[i]=akash[l-i-1];
//              akash[l-i-1]=temp;
//
//          }
//          for(int element:akash){
//              System.out.println(element);
//          }

//
       //problem 6
//        find maximum value
//        int[]akash={12,34,50000,78,89,900};
//        int max=0;
//        for(int elewment:akash){
//            if(elewment>max) {
//                max = elewment;
//
//            }
//        }
//        System.out.println(max);



//        problem7
//        int[]akash={12,34,50000,78,89,900};
//        int min=Integer.MAX_VALUE;
//        for(int elewment:akash){
//            if(elewment<min) {
//                min = elewment;
//
//            }
//        }
//        System.out.println(min);




//
////        problem 8
//        int[]arr={12,34,56,78,90,87,65};
//        boolean issorted=true;
//        for(int i=0;i< arr.length-1;i++){
//            if(arr[i]>arr[i+1]){
//                issorted=false;
//                break;
//            }
//        }
//        if(issorted){
//            System.out.println("this aary is sorted");
//        }
//else {
//            System.out.println("arry is not sorted");
//        }
//        }
//    }

