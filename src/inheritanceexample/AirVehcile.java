package inheritanceexample;

public class AirVehcile extends Vehicle {

    public void travelsOnAir(){
        super.color = "green";
        System.out.println("color is : "+super.color);
        System.out.println("travels on air");
    }

    @Override
    public void start() {
        super.start();
        System.out.println("air vehicle has started");
    }

    @Override
    public void stop() {
        System.out.println("air vehicle has stopped");
    }

    @Override
    public void fuel() {
        System.out.println("air vehicle fueled");
    }
}
