/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */

public abstract class Drone implements Chargeable {

    private String id;
    private String model;
    private int battery;
    private double maxPayload;
    private String status = "AVAILABLE";

    public Drone(String i, String m, int b, double p) {
        this.id = i;
        this.model = m;
        setBattery(b);
        this.maxPayload = p;
    }

    public void setBattery(int b) {
        if (b < 0) {
            this.battery = 0;
        } else if (b > 100) {
            this.battery = 100;
        } else {
            this.battery = b;
        }
    }

    public void setStatus(String s) {
        this.status = s;
    }

    public String getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public int getBattery() {
        return battery;
    }

    public double getMaxPayload() {
        return maxPayload;
    }

    public String getStatus() {
        return status;
    }

    public abstract double calculateFee(Parcel p);

    public abstract int batteryCost();

    public double deliver(Parcel p) throws LowBatteryException, OverweightException {
        if (battery < 20) {
            throw new LowBatteryException("Battery is below 20%");
        }
        if (p.getWeight() > maxPayload) {
            throw new OverweightException("Parcel is too heavy");
        }
        status = "IN_FLIGHT";
        double fee = calculateFee(p);
        setBattery(battery - batteryCost());
        status = "AVAILABLE";
        return fee;
    }

    public void show() {
        System.out.println(id + " | " + model + " | " + battery + "% | " + status);
    }
}