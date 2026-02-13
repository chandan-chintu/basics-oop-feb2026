package classesandobjects;

public class MainClass {
    public static void main(String[] args) {
        System.out.println("Hello everyone, welcome to Spring 1 module!!!");

        // creating objects
        Student student1 = new Student();
        System.out.println("student1 is : "+student1);

        // assigning values
        student1.id = 123;
        student1.name = "Ajay";
        student1.email = "ajay123@gmail.com";
        student1.grade = "7th grade";
        student1.dob = "12/12/2014";

        System.out.println("student1 after assigning values is : "+student1);

        // it will create object and assign values in parameterized constructor
        Student student2 = new Student(234,"Vijay","12/12/2014","vijay@gmail.com","7th grade");
        System.out.println("student2 is : "+student2);

        //static examples
        Demo d1 = new Demo();
        System.out.println("abc is : "+d1.abc);
        System.out.println("xyz is : "+Demo.xyz);
        d1.demo1();
        Demo.demo2();

        // final variables
        final int aaa=800;
        int bbb=700;
        System.out.println("aaa is : "+aaa);
        System.out.println("bbb is : "+bbb);

        bbb=555;
       // aaa=455; cannot change its value since it is final

    }
}
