package Operators.LogicalNot;

public class Lab248_249_250_251 {
    public static void main(String[] args) {
        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);

        //======== Lab 249 ============
        int a =99;
        int b=657;
        boolean b1= (a == 99) && (b == 657);
        boolean b2 =(a== 99) && (b ==650);
        System.out.println(b1+"\t"+b2);

        //======= Lab 250============
        int c =12;
        boolean b3 = c > 10 && c++<5;
        System.out.println(c+"\t"+b3);
        boolean b4 = c > 15 && c++<5;
        System.out.println(b4);

    }
}
