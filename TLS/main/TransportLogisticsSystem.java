package TLS.main;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;

import FactoryPattern.VehicleFactory;
import TLS.Exception.OverCapacityException;
import TLS.Exception.RouteNotFoundException;
import TLS.Vehicles.Route;
import TLS.Vehicles.Truck;
import TLS.Vehicles.Vehicle;

public class TransportLogisticsSystem {

    public static void main(String[] args) {

        try {
            // -------- Routes --------
            List<Route> routes = new ArrayList<>();
            routes.add(new Route("Route-1", 120));
            routes.add(new Route("Route-2", 80));
            routes.add(new Route("Route-3", 150));

            if (routes.isEmpty()) {
                throw new RouteNotFoundException("No routes available");
            }

            // -------- Vehicles (via Factory) --------
            Truck truck = (Truck) VehicleFactory.createVehicle("truck");
            Vehicle van = VehicleFactory.createVehicle("van");

            int requiredLoad = 700;
            if (requiredLoad > truck.getCapacity()) {
                throw new OverCapacityException("Vehicle capacity exceeded");
            }

            // -------- Simple cost planner --------
            Map<Route, Double> costMap = new HashMap<>();
            PriorityQueue<Entry<Route, Double>> pq =
                    new PriorityQueue<>(Map.Entry.comparingByValue());

            for (Route r : routes) {
                // very simple cost function: distance only
                double cost = r.getDistance();
                costMap.put(r, cost);
                pq.add(Map.entry(r, cost));
            }

            // -------- Best Route --------
            Entry<Route, Double> bestRoute = pq.poll();

            // -------- Output to file --------
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("plan.txt"))) {
                bw.write("Optimized Transport Plan");

                bw.write("Route: " + bestRoute.getKey().getName() + "");

                bw.write("Minimum Cost: " + bestRoute.getValue() + "");

            }

            System.out.println("Optimized plan saved to plan.txt");

        } catch (OverCapacityException | RouteNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
    }
}