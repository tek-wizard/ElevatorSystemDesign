import java.util.List;

public class InButtons {
    private final List<Floor> floors;
    private ElevatorCar elevatorCar;

    public InButtons(List<Floor> floors) {
        this.floors = floors;
    }

    void setElevatorCar(ElevatorCar elevatorCar) {
        this.elevatorCar = elevatorCar;
    }

    void press(Floor floor) {
        if (!floors.contains(floor)) {
            throw new IllegalArgumentException("Invalid floor selected");
        }
        if (elevatorCar == null) {
            throw new IllegalStateException("Buttons are not attached to an elevator");
        }
        elevatorCar.addDestination(floor);
    }

    void pressEmergency() {
        Emergency.emergency();
    }
}
