package accessModifier;

class c1{
    public int a;
    private int b=9;
    protected int c;
     int d;
     public void Test(){
         System.out.println(a);
         System.out.println(b);
         System.out.println(c);
         System.out.println(d);
     }

}
public class Same_class {
    public static void main(String[] args) {
        c1 c = new c1();
        c.a= 1;
        c.c = 2;
        c.d = 2;
        c.Test();
    }
}
