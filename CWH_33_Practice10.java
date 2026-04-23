class Cylender {
    private int radius;
    private int height;

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public double surfaceArea() {
        return 2 * 3.14 * radius * radius + 2 * 3.14 * radius * height;
    }

    public double volume() {
        return 2 * 3.14 * radius * height;
    }

    public Cylender(int myRadius, int myHeight) {
        radius = myRadius;
        height = myHeight;

    }
}

    class rectangle{
     int lenth;
     int breath;
 public  rectangle(){

 }
 public  rectangle(int mylenth,int mybreath){
     lenth=mylenth;
     breath=mybreath;
 }
 public  int getLenth(){
     return  lenth;
 }
 public int getBreath(){
     return breath;
 }

    }













public class CWH_33_Practice10 {
    public static void main(String[] args) {
//        Cylender akash=new Cylender(23,45);
////        akash.setHeight(12);
//        System.out.println(akash.getHeight());
////        akash.setRadius(9);
//        System.out.println(akash.getRadius());
//        System.out.println(akash.surfaceArea());
//        System.out.println(akash.volume());

        rectangle akash=new rectangle(23,45);
        System.out.println(akash.getLenth());
        System.out.println(akash.getBreath());

        //using oops create a game guess the number once

    }
}
