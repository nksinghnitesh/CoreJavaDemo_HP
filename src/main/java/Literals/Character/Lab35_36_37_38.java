package Literals.Character;

public class Lab35_36_37_38 {
    public static void main(String[] args) {

        char ch1='a';
        char ch2='j';
        char ch3 ='5';
        char ch4 = '*';
        System.out.println(ch1+" "+ch2+" "+ch3+" "+ch4);

        //========= Lab36 ========
//        char ch5 ="; // empty space
//                System.out.println(ch5);  => java: unclosed string literal--> always ensoluse into
//                single quotation marks
        //======== Lab 37 ======
        char ch6= ' '; // one space
        System.out.println(ch6);
        //======== Lab38 ==============
//        char ch7 = '  '; //double quotation marks
//        System.out.println(ch7);   => java: unclosed character literal -> still we know that character enclose
//        with single quotation marks once you gave double space then character literal didn't undersatand
//        whether about the double space , they always searching where is the anoter single closing is avilable.



    }
}
