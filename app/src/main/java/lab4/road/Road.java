package lab4.road;

import java.util.ArrayList;
import java.util.List;

import lab4.human.Human;
import lab4.transport.Vehicle;

public class Road {
    public final List<Vehicle<? extends Human>> carsInRoad = new ArrayList<>();

    public void addCarToRoad(Vehicle<? extends Human> vehicle) {
        carsInRoad.add(vehicle);
    }

    public int getCountOfHumans() {
        int count = 0;
        for (Vehicle<? extends Human> v : carsInRoad) {
            count += v.getOccupiedSeats();
        }
        return count;
    }
}
