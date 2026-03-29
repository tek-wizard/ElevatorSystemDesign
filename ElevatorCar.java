
import java.util.Comparator;
import java.util.PriorityQueue;

public class ElevatorCar {
    private final int carId;
    private final InButtons inButtons;
    private Floor atFloor;
    private int weightCapacity;
    private State state;

    private final PriorityQueue<Floor> destinations;

    // Constructor
    public ElevatorCar(int carId, InButtons inButtons, Floor atFloor) {
        this.carId = carId;
        this.inButtons = inButtons;
        this.atFloor = atFloor;
        this.weightCapacity = 700;
        this.state = State.IDLE;
        this.destinations =
                new PriorityQueue<>(Comparator.comparingInt(Floor::getFloorNumber));
        this.inButtons.setElevatorCar(this);
    }

    // setters
    void setState(State state) {
        this.state = state;
    }

    void setWeight(int weight) {
        this.weightCapacity = weight;
    }

    void addDestination(Floor floor) {
        if (floor == null) {
            throw new IllegalArgumentException("Destination floor cannot be null");
        }
        destinations.offer(floor);
        updateStateForNextDestination();
    }

    int getCarId() {
        return carId;
    }

    Floor getAtFloor() {
        return atFloor;
    }

    State getState() {
        return state;
    }

    boolean isAvailable() {
        return state != State.MAINTENANCE && state != State.EMERGENCYSTOP;
    }

    // methods
    void move() throws Exception {
        if (state == State.MAINTENANCE) {
            throw new Exception("Lift UnderMaintenance");
        }
        if (state == State.EMERGENCYSTOP) {
            throw new Exception("Lift is in emergency stop");
        }
        if (destinations.isEmpty()) {
            state = State.IDLE;
            return;
        }

        Floor nextDestination = destinations.peek();
        int currentFloor = atFloor.getFloorNumber();
        int targetFloor = nextDestination.getFloorNumber();

        if (currentFloor < targetFloor) {
            state = State.UP;
        } else if (currentFloor > targetFloor) {
            state = State.DOWN;
        }

        atFloor = nextDestination;
        destinations.poll();
        stop();
        openDoor();
        closeDoor();
        updateStateForNextDestination();
    }

    private void updateStateForNextDestination() {
        Floor nextDestination = destinations.peek();
        if (nextDestination == null) {
            state = State.IDLE;
            return;
        }

        int currentFloor = atFloor.getFloorNumber();
        int targetFloor = nextDestination.getFloorNumber();
        if (currentFloor < targetFloor) {
            state = State.UP;
        } else if (currentFloor > targetFloor) {
            state = State.DOWN;
        } else {
            state = State.IDLE;
        }
    }

    void stop() {
        System.out.println("Elevator " + carId + " stopped at floor " + atFloor.getFloorNumber());
    }

    void openDoor() {
        System.out.println("Opening the door for elevator " + carId);
    }

    void closeDoor() throws Exception {
        if (DoorSensor.check()) {
            throw new Exception("Move Aside");
        }
        if (WeightSensor.check(weightCapacity)) {
            throw new Exception("Overloaded");
        }
        System.out.println("Closing the door for elevator " + carId);
    }
}
