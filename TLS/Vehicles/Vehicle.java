package TLS.Vehicles;

public abstract class Vehicle {
    private final String id;
    private final int capacity;

    public Vehicle(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }
}