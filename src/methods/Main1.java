class Addition {
    int a;
    int b;
    public int addition(int a, int b){
        return a+b;
    }
}
public class Main1{
    public static void main(String[] args){
        Addition ad = new Addition();
       int result= ad.addition(10,20);
        System.out.println(result);

    }
}


