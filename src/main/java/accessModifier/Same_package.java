package accessModifier;

class test2{
    public int x = 1;
    private  int y = 2;
    protected int z = 3;
    int zz = 4;

    public void check(){
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(zz);
        System.out.println("puiblic method");
    }


    private void check3(){
        System.out.println("Private method");
    }

    protected void check4(){
        System.out.println("protected");

    }
    void check5(){
        System.out.println("Default");
    }



}

public class Same_package {
    public static void main(String[] args) {
       test2 t2 = new test2();
        System.out.println(t2.x);
        System.out.println(t2.z);
        System.out.println(t2.zz);
        t2.check();
        t2.check4();
        t2.check5();
//        t2.check3();
    }
}
