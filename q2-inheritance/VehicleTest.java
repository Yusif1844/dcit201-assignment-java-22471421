public class VehicleTest {

    public static void main(String[] args) {

        Vehicle vehicle = new Vehicle("GR-1234-24", 5, 10.0);

        Trotro trotro = new Trotro(
                "GR-2345-24", 14, 5.0, "Accra to Madina");

        Taxi taxi = new Taxi(
                "GR-3456-24", 15.0, true);

        IntercityBus bus = new IntercityBus(
                "GR-4567-24", 50, 30.0, "VIP Jeoun");

        VipBus vipBus = new VipBus(
                "GR-5678-24", 40, 50.0, "STC", true);

        Vehicle[] vehicles = {vehicle, trotro, taxi, bus, vipBus};

        for (Vehicle v : vehicles) {

            System.out.println(v.getDetails());

            System.out.println("Fare for 20 km: GHS "
                    + v.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}
