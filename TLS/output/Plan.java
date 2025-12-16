package TLS.output;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Plan {
    public static void main(String[] args) {
        try {
            double distance = 250.0;   // in km
            double mileage  = 12.5;    // km per liter
            double fuelUsed = distance / mileage;   // liters

            double pricePerLitre = 102.5;           // Rs per litre (example)
            double totalCost = fuelUsed * pricePerLitre;

            BufferedWriter bw = new BufferedWriter(new FileWriter("plan.txt"));

            bw.write("Optimized Transport Plan");
            bw.newLine();
            bw.write("------------------------------");
            bw.newLine();

            bw.write("Selected Route : Hyderabad -> Bangalore");
            bw.newLine();
            bw.write("Vehicle Used   : Truck");
            bw.newLine();
            bw.write("Vehicle ID     : T001");
            bw.newLine();
            bw.write("Distance       : " + distance + " km");
            bw.newLine();
            bw.write("Mileage        : " + mileage + " km/l");
            bw.newLine();
            bw.write("Fuel Used      : " + fuelUsed + " liters");
            bw.newLine();
            bw.write("Total Cost     : " + totalCost + " Rs");   // use calculated cost

            bw.close();
            System.out.println("plan.txt created successfully");
        } catch (IOException e) {
            System.out.println("Error creating plan.txt");
        }
    }
}