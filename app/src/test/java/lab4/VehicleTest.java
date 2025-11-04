package lab4;

import org.junit.jupiter.api.Test;

import lab4.human.Firefighter;
import lab4.human.Passenger;
import lab4.human.Policeman;
import lab4.road.Road;
import lab4.transport.Bus;
import lab4.transport.FireTruck;
import lab4.transport.PoliceCar;
import lab4.transport.Taxi;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {
    @Test
    void testBoardingAndCounting() throws Exception {
        Road road = new Road();
        Bus bus = new Bus(2);
        Taxi taxi = new Taxi(1);
        FireTruck fireTruck = new FireTruck(1);
        PoliceCar policeCar = new PoliceCar(1);

        bus.boardPassenger(new Passenger("Anna"));
        bus.boardPassenger(new Policeman("Mykola"));
        taxi.boardPassenger(new Passenger("Oleh"));
        fireTruck.boardPassenger(new Firefighter("Bohdan"));
        policeCar.boardPassenger(new Policeman("Serhii"));

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        assertEquals(5, road.getCountOfHumans());
    }

    @Test
    void testOverCapacityThrowsException() {
        Bus bus = new Bus(1);
        assertThrows(Exception.class, () -> {
            bus.boardPassenger(new Passenger("A"));
            bus.boardPassenger(new Passenger("B"));
        });
    }

    @Test
    void testUnboardMissingPassengerThrowsException() {
        Taxi taxi = new Taxi(1);
        assertThrows(Exception.class, () -> {
            taxi.unboardPassenger(new Passenger("Ghost"));
        });
    }
}
