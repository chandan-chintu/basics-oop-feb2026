package classesandobjects;

public class Demo {

    public int abc=100; // non-static variable - object is required
    public static int xyz=200;// static variable - object is not required

    public void demo1(){
        System.out.println("demo1 non static method");
    }

    public static void demo2(){
        System.out.println("demo2 static method");
    }
}
