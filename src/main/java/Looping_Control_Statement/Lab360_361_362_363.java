package Looping_Control_Statement;

public class Lab360_361_362_363 {
    public static void main(String[] args) {
        for(int a=1,b=99;a<=10;a++,b++){
            System.out.print(a+"\t"+b+"\t");
        }
        System.out.println("\n"+"=====Lab361=======");

        int c;
        char ch;
        float f;
        String str;
        for(c=5,ch='A',f=123456.78f,str=""; c>=0;c--,ch++,f/=10,str+=ch){
            System.out.println(c+"\t"+ch+"\t"+f+"\t"+str);
        }

        System.out.println("=====Lab=========");


    }
}
