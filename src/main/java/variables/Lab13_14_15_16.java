package variables;

// Declaration and Initialization multiple variable of single type in one variable declaration statement;
//syntax:    [modifires] <Datatypes> <var1>=<val1>,<var2>=<val2>,<var3>=<val3>.......;
//ex.
// int a=120, b=76,c=56;
// String str1="nitesh",str2="kumar", str3="singh";
//boolean b1=true,boolean b2=false;


public class Lab13_14_15_16 {
    public static void main(String[] args) {
        String name1="nitesh",name2="kumar",name3="singh";
        System.out.println(name1+" "+name2+" "+name3);

        int a=10,b=20,c=30;
        System.out.println(a+" "+b+" "+c);

        String str1,str2;
        String str3=str1=str2="nksingh";
        System.out.println(str1+" "+str2+" "+str3);

       /* int d = e = f =88;
        System.out.println(d+" "+e+" "+f);

        java: cannot find symbol
  symbol:   variable e
  location: class variables.Lab13_14_15_16

  Details:--> here we didn't declare the variable likewise int d,e,f; so we know that without declaration
  initilizarion is not possible that's why this error is throwing;
  vvi-> before declaration how the jvm know whether this variable is declared then initializarion the default value
  than once you initialize the value then the default value which declared by the jvm it will replaced by the
  original value which initialized by you or by the users.
        */
    }

}
