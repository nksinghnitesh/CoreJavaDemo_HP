package Operators.Conditional_Operators;

import jdk.swing.interop.SwingInterOpUtils;

public class Lab261_262_263_264 {
    public static void main(String[] args) {
        int a = true ? 10 : 20;
        System.out.println(a);
        int b = false ? 10 : 20;
        System.out.println(b);

//        int c =20>10 ? 10:20.0;
//        System.out.println(c);
        double d =  20>10 ? 10 :20.0;
        System.out.println(d);
//
//        int e = 10>20 ?10:"TWENTY";
//        System.out.println(e);   // java: incompatible types: bad type in conditional expression
//        java.lang.String cannot be converted to int
//======================= Lab266 ==================
//        String str = 10>20 ? 10: "TWENTY";
//        System.out.println(str);    java: incompatible types: bad type in conditional expression
//    int cannot be converted to java.lang.String
//========================== Lab 267=============
        Object obj = 10>20 ? 10: "twenty";
        System.out.println(obj);
//============ Lab268 ===========
        int f=10;
        int g = 20;
        int max = f > g ? f:g;
        System.out.println(max);
        //===============Lab269============

        int i1=10;
        int i2 =20;
        int min = i1<i2 ? i1:i2;
        System.out.println(min);
        //========= Lab270 ============
        int d1=10;
        int d2 = 23;
        int d3 =12;
        int max2= (d1>d2)?((d1>d3)?d1:d3):((d2>d3)?d2:d3);
        System.out.println(max2);



    }
}


