package lab4;

import lab4.human.Firefighter;
import lab4.human.Passenger;
import lab4.human.Policeman;
import lab4.road.Road;
import lab4.transport.Bus;
import lab4.transport.FireTruck;
import lab4.transport.PoliceCar;
import lab4.transport.Taxi;

public class App {
    public static void main(String[] args) throws Exception {
        Bus bus = new Bus(3);
        Taxi taxi = new Taxi(2);
        FireTruck fireTruck = new FireTruck(2);
        PoliceCar policeCar = new PoliceCar(2);

        bus.boardPassenger(new Passenger("Ivan"));
        bus.boardPassenger(new Policeman("Petro"));

        taxi.boardPassenger(new Firefighter("Oksana"));

        fireTruck.boardPassenger(new Firefighter("Stepan"));

        policeCar.boardPassenger(new Policeman("Andriy"));

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        System.out.println("Total humans on road: " + road.getCountOfHumans());
    }
}
