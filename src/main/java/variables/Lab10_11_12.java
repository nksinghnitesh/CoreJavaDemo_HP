package variables;

// Declaration multiple variable of single type in one variable declaration statement.
// syntax  [modifiers] <Data Type> <var1>,<var2>,<var3>..........;
// Ex: byte b1,b2,b3;
// int a,b,c;
// char ch1,ch2,ch3;
//String st1,st2,st3;

// Initialization multiple variable with same value
//syntax:   <var1>=<var2>=<var3>=<value/expression>;
//ex: a=b=c=9999;
// str1=str2=str2="nksingh";

public class Lab10_11_12 {

    public static void main(String[] args) {
       // int a, byte b;  // error <identifier> expected
       // System.out.println(a);
       // System.out.println(b);

        int c,d,e;
        c=d=e=199;
        System.out.println(c+"\t"+d+"\t"+e);

        String str1,str2,str3;
        str1=str2=str3="nksingh";
        System.out.println(str1+"\t"+str2+"\t"+str3);
    }
}
