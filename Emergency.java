import java.util.List;

public class Emergency {
    private static List<ElevatorCar> cars;

    static void setCars(List<ElevatorCar> cars){
        Emergency.cars=cars;
    }

    static void emergency(){
        System.out.println("all cars are being shut down");
        for(ElevatorCar car:cars){
            car.stop();
            car.setState(State.EMERGENCYSTOP);
        }
    }
}
