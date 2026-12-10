package variables;

public class Lab1 {
    public static void main(String[] args) {
        Hello h1 = new Hello();
   h1.display();
        //System.out.println(obj);
    }
}
class Hello{
    //bbcsilfd any ref type

    byte b1;
    boolean bl;
    char ch;
    short sh;
    int i;
    long l;
    float fl;
    double du;
    String name;

    public void display(){
        System.out.println(b1+"\t"+bl+"\t"+ch+"\t"+sh+"\t"+i+"\n"+l+"\t"+fl+"\t"+du+"\n"+name);
    }
}
