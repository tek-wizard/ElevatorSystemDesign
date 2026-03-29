import java.util.List;

public class ShortestPathCallStrategy implements CallStrategy {
    private final List<ElevatorCar> cars;

    ShortestPathCallStrategy(List<ElevatorCar> cars) {
        this.cars = cars;
    }

    public ElevatorCar assignCar(Floor requestedFloor, State requestedDirection) {
        ElevatorCar bestCar = null;
        int bestDistance = Integer.MAX_VALUE;

        for (ElevatorCar car : cars) {
            if (!car.isAvailable()) {
                continue;
            }
            int distance =
                    Math.abs(
                            car.getAtFloor().getFloorNumber()
                                    - requestedFloor.getFloorNumber());
            if (distance < bestDistance) {
                bestDistance = distance;
                bestCar = car;
            }
        }

        if (bestCar == null) {
            throw new IllegalStateException("No elevator is available");
        }
        return bestCar;
    }
}
