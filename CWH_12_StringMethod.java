import com.sun.security.jgss.GSSUtil;

import java.util.Locale;
import java.util.Scanner;

public class CWH_12_StringMethod {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
      String name="akash kumar behera";

//int vale=name.length();
//        System.out.println(vale);
//
//        String listener=name.toLowerCase();
//        System.out.println(listener);
//
//        String ustring=name.toUpperCase();
//        System.out.println(ustring);
//
//
//        String NonTrimedString="     Akash ";
//      System.out.println(NonTrimedString);
//
//      String trimed=NonTrimedString.trim();
//      System.out.println(trimed);

      System.out.println(name.substring(3));
        System.out.println(name.substring(1,4));
        System.out.println(name.replace("akash","bikas"));
        System.out.println(name.replace('a','b'));
        System.out.println(name.startsWith("aka"));
        System.out.println(name.startsWith("bika"));

        System.out.println(name.endsWith("b"));

        System.out.println(name.charAt(2));
        System.out.println(name.indexOf('k'));

        System.out.println(name.lastIndexOf("sh"));

        System.out.println(name.equals("akash" ));
      System.out.println(name.equalsIgnoreCase("akash"));






        }
}
