package Literals.String;

public class Lab80_81_82_83 {
    public static void main(String[] args) {

        String dir1 = "D:\new\test\batch";
        System.out.println(dir1);
        String dir2 ="D:\\new\\test\\batch";
        System.out.println(dir2);

        //========== Lab81 ==========
//        String dir3 = "D:\java\core";
//        System.out.println(dir3);  // output java: illegal escape character

        //=========== Lab 82 =======================

        String dir4 = "D:\\java\\core";
        System.out.println(dir4);  // output D:\java\core

        //========= Lab83 ============

        String str1 = "Octal of 65 is \101";
        System.out.println(str1);
        String str2 = "Octal of 65 is \\101";
        System.out.println(str2);


    }
}
