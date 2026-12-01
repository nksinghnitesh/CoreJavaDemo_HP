package Constants;

public class Lab21_22_23_24 {
    public static void main(String[] args) {
        int a=99;
        System.out.println(a);
        a=88;
        System.out.println(a);
        //==========
//
//        final int A=90;
//        System.out.println(A);
//        A=9;
//        System.out.println(A);
        /*  CE:-> java: cannot assign a value to final variable A
        here in line 13:-> compiler saw there are alredy defined a final variable A=90; if we trying to modified
        during the execution of the program it'll throw ce:-> cannot assign a value to final variable A
        bcz
        final variable once initialized you cannot modified because final variable is Constant(स्थिर,अचल,not modifible).

        ===========
         */

        final int A;
        System.out.println("hello guys");
        // executed successfully with "hello guys"
        //=======================
//        final int B;
//        System.out.println(B);
        /*  CE:->
        java: variable B might not have been initialized
        here complile time error is thrown because we know that once final variable declare you need to initialiaed
        because
     Local variables never receive default values from JVM, whether they are final or non-final.
     Q. why jvm not assigned default value for local variable
     ans:-> for ex:->
     Actually the JVM never gets a chance here.Why?
          Because compilation fails.
          .java file
     ↓
Compiler checks code
     ↓
Compile Error
     ↓
No .class file generated
     ↓
JVM never runs
For your code:
final int B;

System.out.println(B);the compiler stops the process before JVM starts.
So the JVM never has an opportunity to assign anything.


         */

    }
}
