package Constants;

public class Lab25_26_27_28 {
    public static void main(String[] args) {
        final int A;
        A=99;
        System.out.println(A);
        //========== Lab 26
        final int B;
        B=88;
        System.out.println(B);
//        B=95;
//        System.out.println(B);//ERROR->java: variable B might already have been assigned
        //=======Lab27
//        const int a=99;
//        System.out.println(a); java: illegal start of expression
        
        //=========Lab28
        final int i=9;
        System.out.println(i);
        System.out.println(i+90);// output 99;
        /*
        why because i is replaced by jvm here i=9 means the place of i =9 so 9+90=99-> output
        means
        System.out.println(i+90);
        JVM Convert below likewise below:
        System.out.println(9+90);/
         */

    }
}
