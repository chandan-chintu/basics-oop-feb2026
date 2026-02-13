package inheritanceexample;

public class MainInheritanceClass {
    public static void main(String[] args) {

        System.out.println("-----------parent vehicle class-----------");
        Vehicle vehicle = new Vehicle();
        vehicle.start();
        vehicle.stop();
        vehicle.fuel();

        System.out.println("-----------child water vehicle class-----------");
        WaterVehicle waterVehicle = new WaterVehicle();
        waterVehicle.start();
        waterVehicle.stop();
        waterVehicle.fuel();
        waterVehicle.travelsOnWater();

        System.out.println("-----------child air vehicle class-----------");
        AirVehcile airVehcile = new AirVehcile();
        airVehcile.start();
        airVehcile.stop();
        airVehcile.fuel();
        airVehcile.travelsOnAir();

        System.out.println("-----------child road vehicle class-----------");
        RoadVehicle roadVehicle = new RoadVehicle();
        roadVehicle.start();
        roadVehicle.stop();
        roadVehicle.fuel();
        roadVehicle.travelsOnRoad();
    }
}
