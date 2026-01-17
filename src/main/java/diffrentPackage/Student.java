package diffrentPackage;

import accessModifier.accessPublic;

class child extends accessPublic{
    void display(){
        System.out.println("Display child");
        System.out.println(roll);
        proMethod();

    }
}

public class Student {
    public static void main(String[] args) {
        accessPublic acc = new accessPublic();
        acc.age= 20;
        acc.pubRun();
        child c = new child();
        c.age = 23;
        c.display();
        c.pubRun();

    }
}
