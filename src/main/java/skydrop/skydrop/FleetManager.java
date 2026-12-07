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

public class FleetManager {

    private ArrayList<Drone> drones = new ArrayList<>();
    private ArrayList<DeliveryRecord> records = new ArrayList<>();

    public void addDrone(Drone d) throws DuplicateDroneException {
        for (int i = 0; i < drones.size(); i++) {
            if (drones.get(i).getId().equals(d.getId())) {
                throw new DuplicateDroneException("Drone " + d.getId() + " already exists");
            }
        }
        drones.add(d);
    }

    public void removeDrone(String id) {
        for (int i = 0; i < drones.size(); i++) {
            if (drones.get(i).getId().equals(id)) {
                drones.remove(i);
            }
        }
    }

    public Drone selectBestDrone(Parcel p) {
        Drone best = null;
        for (int i = 0; i < drones.size(); i++) {
            Drone d = drones.get(i);
            if (d.getStatus().equals("AVAILABLE") && d.getBattery() >= 20
                    && d.getMaxPayload() >= p.getWeight()) {
                if (best == null || d.getMaxPayload() < best.getMaxPayload()) {
                    best = d;
                }
            }
        }
        return best;
    }

    public void chargeAll() {
        for (int i = 0; i < drones.size(); i++) {
            drones.get(i).charge();
        }
    }

    public void addRecord(DeliveryRecord r) {
        records.add(r);
    }

    public double getTotalRevenue() {
        double total = 0;
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getOutcome().equals("SUCCESS")) {
                total = total + records.get(i).getFee();
            }
        }
        return total;
    }

    public double getAverageBattery() {
        if (drones.size() == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < drones.size(); i++) {
            sum = sum + drones.get(i).getBattery();
        }
        return sum / drones.size();
    }

    public int getAvailableCount() {
        int count = 0;
        for (int i = 0; i < drones.size(); i++) {
            if (drones.get(i).getStatus().equals("AVAILABLE")) {
                count++;
            }
        }
        return count;
    }

    public int getLowBatteryCount() {
        int count = 0;
        for (int i = 0; i < drones.size(); i++) {
            if (drones.get(i).getBattery() < 20) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<Drone> getDrones() {
        return drones;
    }

    public ArrayList<DeliveryRecord> getRecords() {
        return records;
    }
}   
    
    
    

