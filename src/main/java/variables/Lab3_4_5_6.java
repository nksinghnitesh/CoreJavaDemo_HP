package variables;

public class Lab3_4_5_6 {
    int b;
    static int a;
    public static void main(String[] args) {
       // int c;
        System.out.println("local variable without declaration");
        //System.out.println(c);
         //variable c might not have been initialized 'c' is a local vaiable bcz it defined insdie the main method
        // and we know that local variable must be initialize wherever its defined.

        System.out.println(a); //-default falue provided by jvm of int datatype that is 0;

        //System.out.println(b);
        /* that is instance variable, we know that inside main method this instance
       // variable cannot be execute? why because main method is a static context means you can sy it is a static
        // method and we know that inside the static { } block we cannot define because non-static(instance variable)
        // means instance variable b cannot be referenced from static context


          */


    }
}
