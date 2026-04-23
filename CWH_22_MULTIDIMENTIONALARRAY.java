public class CWH_22_MULTIDIMENTIONALARRAY {
    public static void main(String[] args) {
        int [][]akash={{23,34,56,78} ,{23,45,67,78} ,{34,89,90,87}};
          for(int i=0;i< akash.length;i++){
              for(int j=0;j< akash[i].length;j++) {
                  System.out.print(akash[i][j]);
              }
              System.out.println();
          }
    }
}
