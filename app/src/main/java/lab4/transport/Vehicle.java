package lab4.transport;

import java.util.ArrayList;
import java.util.List;

import lab4.human.Human;

public abstract class Vehicle<T extends Human> {
    private final int capacity;
    private final List<T> passengers = new ArrayList<>();

    public Vehicle(int capacity) {
        this.capacity = capacity;
    }

    public int getMaxSeats() {
        return capacity;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void boardPassenger(T passenger) throws Exception {
        if (passengers.size() >= capacity) {
            throw new Exception("No free seats available!");
        }
        passengers.add(passenger);
    }

    public void unboardPassenger(T passenger) throws Exception {
        if (!passengers.remove(passenger)) {
            throw new Exception("Passenger not found in the vehicle!");
        }
    }

    public List<T> getPassengers() {
        return passengers;
    }
}
