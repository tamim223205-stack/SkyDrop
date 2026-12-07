/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */

public class Main {

    public static void main(String[] args) {

        DeliveryService s = new DeliveryService();
        s.start();

        if (s.getFleet().getDrones().size() == 0) {
            s.addDrone(new LightDrone("D1", "Sparrow", 100));
            s.addDrone(new LightDrone("D2", "Swift", 15));
            s.addDrone(new HeavyDrone("D3", "Atlas", 90));
            s.addDrone(new HeavyDrone("D4", "Titan", 100));
            s.addDrone(new ExpressDrone("D5", "Falcon", 80));
        }

        System.out.println("--- Duplicate test ---");
        s.addDrone(new LightDrone("D1", "Copy", 50));

        Customer c1 = new Customer("Rahim", "01711111111");
        Customer c2 = new Customer("Karim", "01822222222");

        System.out.println("--- Making deliveries ---");
        s.deliver(new Parcel("P1", 1.5, "Dhanmondi", c1));
        s.deliver(new Parcel("P2", 3, "Uttara", c2));
        s.deliver(new Parcel("P3", 8, "Mirpur", c1));
        s.deliver(new Parcel("P4", 1, "Banani", c2));

        Drone d1 = s.getFleet().getDrones().get(0);
        Drone d2 = s.getFleet().getDrones().get(1);
        s.deliverWith(d1, new Parcel("P5", 5, "Gulshan", c2));
        s.deliverWith(d2, new Parcel("P6", 1, "Motijheel", c1));

        System.out.println("--- Charging all drones ---");
        s.chargeAll();

        s.showAll();
        s.end();
    }
}