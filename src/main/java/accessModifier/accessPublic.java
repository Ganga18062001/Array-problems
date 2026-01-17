package accessModifier;

public class accessPublic {
    public int age;
    private int mark;
    String name ;
    protected int roll;
    public void pubRun(){
        System.out.println("Public method"+age);
    }

    void defMethod(){
        System.out.println("Default method"+name);
    }
    private void priMethod(){
        System.out.println("Private method"+roll);
    }
    protected void proMethod(){
        System.out.println("Protected method"+mark);
    }

    public static void main(String[] args) {
        accessPublic acc = new accessPublic();
        acc.age= 20;
        acc.name="Ram";
        acc.mark= 45;
        acc.roll= 52;

        acc.pubRun();;
        acc.defMethod();
        acc.proMethod();
        acc.priMethod();

    }
}
