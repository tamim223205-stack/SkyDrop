/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    public void saveFleet(ArrayList<Drone> drones) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("fleet.txt"));
            for (int i = 0; i < drones.size(); i++) {
                Drone d = drones.get(i);
                String type = "Light";
                if (d instanceof HeavyDrone) {
                    type = "Heavy";
                }
                if (d instanceof ExpressDrone) {
                    type = "Express";
                }
                bw.write(type + "," + d.getId() + "," + d.getModel() + "," + d.getBattery());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Could not save fleet: " + e.getMessage());
        }
    }

    public ArrayList<Drone> loadFleet() {
        ArrayList<Drone> drones = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("fleet.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] s = line.split(",");
                try {
                    int b = Integer.parseInt(s[3]);
                    if (s[0].equals("Light")) {
                        drones.add(new LightDrone(s[1], s[2], b));
                    } else if (s[0].equals("Heavy")) {
                        drones.add(new HeavyDrone(s[1], s[2], b));
                    } else {
                        drones.add(new ExpressDrone(s[1], s[2], b));
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Bad battery value, line skipped: " + line);
                }
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("fleet.txt not found, starting with default data");
        } catch (IOException e) {
            System.out.println("Could not read fleet: " + e.getMessage());
        }
        return drones;
    }

    public void saveRecords(ArrayList<DeliveryRecord> records) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("deliveries.txt"));
            for (int i = 0; i < records.size(); i++) {
                bw.write(records.get(i).toLine());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Could not save records: " + e.getMessage());
        }
    }

    public ArrayList<DeliveryRecord> loadRecords() {
        ArrayList<DeliveryRecord> records = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("deliveries.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] s = line.split(",");
                try {
                    Customer c = new Customer(s[4], s[5]);
                    Parcel p = new Parcel(s[1], Double.parseDouble(s[2]), s[3], c);
                    records.add(new DeliveryRecord(s[0], p, Double.parseDouble(s[6]), s[7], s[8]));
                } catch (NumberFormatException e) {
                    System.out.println("Bad number, line skipped: " + line);
                }
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("deliveries.txt not found, starting with no records");
        } catch (IOException e) {
            System.out.println("Could not read records: " + e.getMessage());
        }
        return records;
    }

    public void writeReport(FleetManager f) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("daily_report.txt"));
            bw.write("Average battery: " + f.getAverageBattery());
            bw.newLine();
            bw.write("Available drones: " + f.getAvailableCount());
            bw.newLine();
            bw.write("Low battery drones: " + f.getLowBatteryCount());
            bw.newLine();
            bw.write("Deliveries:");
            bw.newLine();
            for (int i = 0; i < f.getRecords().size(); i++) {
                bw.write(f.getRecords().get(i).toLine());
                bw.newLine();
            }
            bw.write("Total revenue: " + f.getTotalRevenue());
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Could not write report: " + e.getMessage());
        }
    }
} 
    
    
    
    

