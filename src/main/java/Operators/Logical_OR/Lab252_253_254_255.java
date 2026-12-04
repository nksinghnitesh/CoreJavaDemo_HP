package Operators.Logical_OR;

public class Lab252_253_254_255 {
    public static void main(String[] args) {
        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);

        //========= Lab253 =============

        int a = 99;
        int b = 657;
        boolean b1 = (a == 99) || (b == 657);
        boolean b2 = (a == 99 )|| (b == 650);
        boolean b3 =(a == 90) || (b == 650);
        System.out.println(b1+"\t"+b2+"\t"+b3);

        //======== Lab254 ===============

        int c =12;
        boolean b4 = c>10 || c++<5;
        boolean b5 = c > 15 || c++<5;
        System.out.println(b4+"\t"+b5);
    }
}
