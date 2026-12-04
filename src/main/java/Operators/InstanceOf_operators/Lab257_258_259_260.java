package Operators.InstanceOf_operators;

public class Lab257_258_259_260 {
    public static void main(String[] args) {
        Hello h1 = new Hello();
        Object obj = new Hello();
        System.out.println(h1 instanceof Hello);
        System.out.println(h1 instanceof Object);
       // System.out.println(h1 instanceof String); // java: incompatible types: Operators.InstanceOf_operators.Hello
        // cannot be converted to java.lang.String

        System.out.println(obj instanceof Hello);
        System.out.println(obj instanceof Object);
        System.out.println(obj instanceof String);
        Hello h2=null;
        String str =null;
        System.out.println(h2 instanceof Hello);
        System.out.println(str instanceof String);


    }
}
class Hello{

}
