import java.util.List;

public class ElevatorSystem {
    private final List<Floor> floors;
    private final CallStrategy callStrategy;
    private final List<ElevatorCar> cars;

    public ElevatorSystem(List<Floor> floors, CallStrategy callStrategy, List<ElevatorCar> cars) {
        this.floors = floors;
        this.callStrategy = callStrategy;
        this.cars = cars;

        Emergency.setCars(cars);
    }

    ElevatorCar requestElevator(Floor floor, State requestedDirection) {
        ElevatorCar selectedCar = callStrategy.assignCar(floor, requestedDirection);
        selectedCar.addDestination(floor);
        return selectedCar;
    }

    List<Floor> getFloors() {
        return floors;
    }

    List<ElevatorCar> getCars() {
        return cars;
    }
}
