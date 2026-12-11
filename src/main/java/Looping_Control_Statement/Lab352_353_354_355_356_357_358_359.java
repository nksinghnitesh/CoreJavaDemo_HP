package Looping_Control_Statement;

public class Lab352_353_354_355_356_357_358_359 {
    public static void main(String[] args) {
        int i =1;
        for(; i<=10;i++)
            System.out.print(i+"\t");
        System.out.print("After: "+i+"\n");

        System.out.println("====== lab353 ========");

        for(int a=1;a<=10;a++){
            int b=99;
            System.out.print(b+"\t");
        }
       // System.out.println(a);

        System.out.println("=======Lab354 ====");
        int c=0;
        for(int d=1;d<=10;d++){
            System.out.print(c+"\t");
            c++;
        }
        System.out.println("after:"+c);

        System.out.println("==============Lab355==========");
//        int d=0;
//        for(int d=1;d<=10;d++){
//            System.out.println(d);
//        }  ==> Variable d is already defined  in method main(java.lang.String[])

        System.out.println("====Lab356======");

        int e=1;
        for(;e<=10;){
            System.out.print(e+"\t");
            e++;
        }

        System.out.println("========Lab357");
//        for(;;)
//            System.out.println("nksingh");  ===> Loop will run for infite times use ctrl+c to stop this

        System.out.println("======= Lab358=======");
//
//        for(int f=1,char ch ='A';f++){
//            System.out.println(f); Java <identifier> expected means multiple variable with diffn type are not allowed

//        }
        System.out.println("=======Lab359=====");

        for(int g=1,h=99;g<=10;g++){
            System.out.print(g+"\t"+h+"\t");
            h++;
        }


    }
}
