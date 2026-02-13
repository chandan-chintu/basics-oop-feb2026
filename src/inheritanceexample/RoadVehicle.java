package inheritanceexample;

public class RoadVehicle extends Vehicle{

    public void travelsOnRoad(){
        System.out.println("travels on road");
    }

    @Override
    public void start() {
        System.out.println("road vehicle has started");
    }

    @Override
    public void stop() {
        System.out.println("road vehicle has stopped");
    }

    @Override
    public void fuel() {
        System.out.println("road vehicle fueled");
    }
}
