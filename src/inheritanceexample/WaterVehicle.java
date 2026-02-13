package inheritanceexample;

public class WaterVehicle extends Vehicle{

    public void travelsOnWater(){
        System.out.println("travels on water");
    }

    @Override
    public void start() {
        System.out.println("water vehicle has started");
    }

    @Override
    public void stop() {
        System.out.println("water vehicle has stopped");
    }

    @Override
    public void fuel() {
        System.out.println("water vehicle fueled");
    }
}
