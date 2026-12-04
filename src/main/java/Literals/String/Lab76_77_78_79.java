package Literals.String;

public class Lab76_77_78_79 {
    public static void main(String[] args) {
//        String str1 = null;
//        System.out.println(str1);
//        int x = str1.length();
      //  System.out.println(x);//Exception in thread "main" java.lang.NullPointerException:
        // Cannot invoke "String.length()" because "str1" is null
        // ================== Lab77 ===================

        String str2 ="";
        System.out.println(str2);
        int len= str2.length();
        System.out.println(len); // output=0
        //========== Lab78 ===========

        String str3 = "JLC123@$IndiaA";
        System.out.println(str3);
        int len1 = str3.length();
        System.out.println(len1);  // output 14

        //========= Lab79 ===================

        String str4 = "ASCII code of 65";
        System.out.println(str4);
        // output  ASCII code of 65
        String str5 = "UNICode of A is \u0041";
        System.out.println(str5);  // UNICode of A is A

        String str6 = "UNICODE of A is \\u0041";
        System.out.println(str6); //  UNICODE of A is \u0041

    }
}
