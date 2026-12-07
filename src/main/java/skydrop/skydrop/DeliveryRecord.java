/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */
public class DeliveryRecord {

    private String droneId;
    private Parcel parcel;
    private double fee;
    private String outcome;
    private String reason;

    public DeliveryRecord(String d, Parcel p, double f, String o, String r) {
        this.droneId = d;
        this.parcel = p;
        this.fee = f;
        this.outcome = o;
        this.reason = r;
    }

    public double getFee() {
        return fee;
    }

    public String getOutcome() {
        return outcome;
    }

    public void show() {
        System.out.println(droneId + " | " + parcel.getId() + " | "
                + parcel.getCustomer().getName() + " | " + fee + " | "
                + outcome + " | " + reason);
    }
    
        public String toLine() {
        return droneId + "," + parcel.getId() + "," + parcel.getWeight() + ","
                + parcel.getDestination() + "," + parcel.getCustomer().getName() + ","
                + parcel.getCustomer().getPhone() + "," + fee + "," + outcome + "," + reason;
    }
    
    
}  
    
    
    

