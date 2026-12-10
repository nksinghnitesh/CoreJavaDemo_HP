package Operators.LogicalNot;

public class Lab244_245_246_247 {
    public static void main(String[] args) {
        System.out.println(!true);
        System.out.println(!false);

        //========= Lab245 ============
        int a =10;
       // System.out.println(!a);  //java: bad operand type int for unary operator '!'

        //======= Lab246 ========
        int b =10;
        //System.out.println(!b == 10);//java: bad operand type int for unary operator '!'
        System.out.println(!(b == 10));
    }
}
