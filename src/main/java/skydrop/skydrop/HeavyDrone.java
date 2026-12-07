/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */
public class HeavyDrone extends Drone {

    public HeavyDrone(String i, String m, int b) {
        super(i, m, b, 10);
    }

    public double calculateFee(Parcel p) {
        double fee = 100 + 15 * p.getWeight();
        if (p.getWeight() > 5) {
            fee = fee + 50;
        }
        return fee;
    }

    public int batteryCost() {
        return 25;
    }

    public void charge() {
        setStatus("CHARGING");
        setBattery(getBattery() + 20);
        setStatus("AVAILABLE");
    
}  
    
    
    
    
    
    
    
}
