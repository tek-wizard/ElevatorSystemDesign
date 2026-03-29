import java.util.List;

public class FcfsCallStartegy implements CallStrategy {
    private final List<ElevatorCar> cars;

    FcfsCallStartegy(List<ElevatorCar> cars) {
        this.cars = cars;
    }

    public ElevatorCar assignCar(Floor requestedFloor, State requestedDirection) {
        for (ElevatorCar car : cars) {
            if (car.isAvailable() && car.getState() == State.IDLE) {
                return car;
            }
        }
        for (ElevatorCar car : cars) {
            if (car.isAvailable()) {
                return car;
            }
        }
        throw new IllegalStateException("No elevator is available");
    }
}
