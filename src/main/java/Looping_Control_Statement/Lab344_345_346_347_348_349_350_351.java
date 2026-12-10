package Looping_Control_Statement;


public class Lab344_345_346_347_348_349_350_351 {
    public static void main(String[] args) {
        System.out.println(1);
        System.out.println(2+"\t"+3+"\t"+4+"\t"+5+"\t"+6+"\t"+7+"\t"+8+"\t"+9+"\t"+10);

        System.out.println("==========Lab345 =========");
        for(int i=0;i<=10;i++){

            System.out.print(i+"\t");

            /* here in line 10 if you do like wise for(int i=0;i<=10;){ sout(i);} then what will happend so ,
            here output like wise 0000000 for infinite time
            Q. why ? ans:-> because the initialization happen only once means int i =0; initialization done.
            2nd condition check i<=10; no you can see here the condition is true so its execute 0 then need for updation
            but there are no updateion so loop is continue going on check condition -> true then execute 0--> again check
            condition and condition is true then execute till infinite time means there are not any holding thngs here..
            but if you update i++ means (i+1)-> (0+1)=1; again (i+1); (1+1)=2;
            so teh whole thing like wise intialization i=0; execute 0(after condition check);+ then went for
            updation and updated successfully (0+1);=1;

             */



        }
//        for(int i=5;i>=10;i++){
//            System.out.println(i);   condition is false so this loop block is not goijng to execute
//        }

        System.out.println("\n"+" ========= lab 347 ============");

        for(int a=0; a<=100;a++){
            if(a % 2==0){
                System.out.print(a+"\t");

            }


        }
       // System.out.println();



        System.out.println("\n"+"================ Lab348 ====");

        for (int c=0;c<=100;c++){
            if(c % 7 ==0){
                System.out.print(c+"\t");
            }
        }

        System.out.println("\n"+"==========Lab349===========");

        int d=5;
        for(int e=1;e<=10;e++){
            System.out.print(d+"*"+e+"="+d*e+"\t");
        }
        System.out.println("\n"+"======== Lab350 =======");

        for(int f=1;f<=10;f++){
            int g=99;
            g++;
            System.out.println(f+"\t"+g);
        }

        System.out.println("\n"+"=====Lab351====");

        for(int h=0;h<=10;h++) {

            System.out.print(h+"\t"+h+"\t");


        }

    }

}
