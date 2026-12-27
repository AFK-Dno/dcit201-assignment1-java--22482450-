// Name: Afadu Francis Kwabena
// Student Id: 22482450
//Question number: 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GT-2345-23", 15, 3.0, "Madina - Circle"),
            new Taxi("GW-3456-22", 10.0, true),
            new IntercityBus("AS-4567-24", 45, 40.0, "STC"),
            new VipBus("GE-5678-25", 33, 40.0, "VIP Jeoun", true)
        };
        String[] types = {"VEHICLE", "TROTRO", "TAXI", "INTERCITY BUS", "VIP BUS"};
        double km = 20;

        System.out.println("TRANSPORT FARES FOR A 20 KM TRIP");

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("\n========== " + types[i] + " ==========");
            System.out.println(vehicles[i].getDetails());
            System.out.printf("Fare: GHS %.2f%n", vehicles[i].calculateFare(km));
        }

        System.out.println("\n========== SUMMARY ==========");
        System.out.printf("%-15s %-12s %s%n", "Type", "Reg", "Fare (GHS)");
        for (int i = 0; i < vehicles.length; i++) {
            System.out.printf("%-15s %-12s %10.2f%n", types[i],
                    vehicles[i].getRegistrationNumber(), vehicles[i].calculateFare(km));
        }
    }
}