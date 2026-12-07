/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */
    
 

import java.util.ArrayList;

public class DeliveryService {

   private FleetManager fleet = new FleetManager();
   private FileManager files = new FileManager();

    public FleetManager getFleet() {
        return fleet;
    }

    public void start() {
        ArrayList<Drone> drones = files.loadFleet();
        for (int i = 0; i < drones.size(); i++) {
            addDrone(drones.get(i));
        }
        ArrayList<DeliveryRecord> records = files.loadRecords();
        for (int i = 0; i < records.size(); i++) {
            fleet.addRecord(records.get(i));
        }
    }

    public void addDrone(Drone d) {
        try {
            fleet.addDrone(d);
        } catch (DuplicateDroneException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deliver(Parcel p) {
        Drone d = fleet.selectBestDrone(p);
        if (d == null) {
            DeliveryRecord r = new DeliveryRecord("None", p, 0, "FAILED", "No suitable drone available");
            fleet.addRecord(r);
            r.show();
        } else {
            deliverWith(d, p);
        }
    }

    public void deliverWith(Drone d, Parcel p) {
        DeliveryRecord r;
        try {
            double fee = d.deliver(p);
            r = new DeliveryRecord(d.getId(), p, fee, "SUCCESS", "None");
        } catch (LowBatteryException e) {
            r = new DeliveryRecord(d.getId(), p, 0, "FAILED", e.getMessage());
        } catch (OverweightException e) {
            r = new DeliveryRecord(d.getId(), p, 0, "FAILED", e.getMessage());
        }
        fleet.addRecord(r);
        r.show();
    }

    public void chargeAll() {
        fleet.chargeAll();
    }

    public void showAll() {
        System.out.println("--- Drones ---");
        for (int i = 0; i < fleet.getDrones().size(); i++) {
            fleet.getDrones().get(i).show();
        }
        System.out.println("--- Deliveries ---");
        for (int i = 0; i < fleet.getRecords().size(); i++) {
            fleet.getRecords().get(i).show();
        }
        System.out.println("Total revenue: " + fleet.getTotalRevenue());
    }

    public void end() {
        files.saveFleet(fleet.getDrones());
        files.saveRecords(fleet.getRecords());
        files.writeReport(fleet);
    }
}  
    
    
    

