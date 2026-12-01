package variables;

public class Lab17_18_19_20 {
    public static void main(String[] args) {
        int b,c;
         int a=b=c=99;  // here we can see b,c is declared and a is here declared and
        // initialized in same line; so decalred and initialization in same line;
        System.out.println(a+" "+b+" "+c);

//        int d,e;
//        int f=10,d=20,e=30;
//        System.out.println(d+" "+e+" "+f);
        /*
        java: variable d is already defined in method main(java.lang.String[])
        here in line 11-> d and e is already define or declared so two times declaration so jvm is confused
        whether one time is already defined or declared then 2nd time no need to define or declared the
        variables that's why jvm throw error whether d and e is already defined.
         */

        int i=i=78;
        System.out.println(i);


//        int d=e; e=99;
//        System.out.println(d+" "+e);
        /*
        here inthe line 24 d is declared but e is not declared so variable e cananot find the right symbol
        that's why error is thrown whether

        java: cannot find symbol
  symbol:   variable e
  location: class variables.Lab17_18_19_20


         */
    }

}
