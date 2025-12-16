package FactoryPattern;

import TLS.Vehicles.Truck;
import TLS.Vehicles.Van;
import TLS.Vehicles.Vehicle;

public class VehicleFactory {

    public static Vehicle createVehicle(String type) {
        switch (type.toLowerCase()) {
            case "truck":
                return new Truck();
            case "van":
                // example van; change capacity if needed
                return new Van("V201", 600);
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}