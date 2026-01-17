package accessModifier;
// class Subject{
//     private int dd;
//
//     public static void main(String[] args) {
//         Subject ss = new Subject();
//         ss.dd= 99;
//         System.out.println(ss.dd);
//     }
//
//}

public class PrivateModi {
    public int hh;
    private int jj;

    private void calculate() {
        int num = 2;
        ;
        int num2 = 5;
        System.out.println("private method");

    }


    public static void main(String[] args) {
    PrivateModi p = new PrivateModi();
    p.calculate();
//    Subject su = new Subject();
////    su.dd();

    }
}
