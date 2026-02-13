package abstractionexample;

public class MainAbstractionClass {
    public static void main(String[] args) {

        //AbstractionDemo abstractionDemo = new AbstractionDemo();
        //we cannot create object for abstract classes, we have to create object for child classes and use them

        AbstarctionChild abstarctionChild = new AbstarctionChild();
        abstarctionChild.demo1();
        abstarctionChild.demo2();
        abstarctionChild.demo3();
        abstarctionChild.demo4();
    }
}
