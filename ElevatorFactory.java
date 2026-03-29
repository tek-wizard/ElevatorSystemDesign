import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ElevatorFactory {
    private List<Floor> floors;
    private CallStrategy callStrategy;
    private List<ElevatorCar> cars;

    public ElevatorSystem getSystem(
            ArrayList<Integer> floors, String callStrategyString, int NumOfCars) {
        this.floors = new ArrayList<>();
        this.cars = new ArrayList<>();

        for (int floorNum : floors) {
            Floor floor = new Floor(floorNum, new OutButtons());
            this.floors.add(floor);
        }
        Collections.sort(this.floors, (first, second) -> first.getFloorNumber() - second.getFloorNumber());

        for (int i = 1; i <= NumOfCars; i++) {
            ElevatorCar elevatorCar =
                    new ElevatorCar(i, new InButtons(this.floors), this.floors.get(0));
            cars.add(elevatorCar);
        }

        if (callStrategyString.equals("fcfs")) {
            this.callStrategy = new FcfsCallStartegy(this.cars);
        } else if (callStrategyString.equals("shortestPath")) {
            this.callStrategy = new ShortestPathCallStrategy(this.cars);
        } else {
            throw new IllegalArgumentException("Unsupported call strategy");
        }

        return new ElevatorSystem(this.floors, this.callStrategy, this.cars);
    }
}
