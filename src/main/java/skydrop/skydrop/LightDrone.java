/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */

public class LightDrone extends Drone {

    public LightDrone(String i, String m, int b) {
        super(i, m, b, 2);
    }

    public double calculateFee(Parcel p) {
        return 50 + 10 * p.getWeight();
    }

    public int batteryCost() {
        return 10;
    }

    public void charge() {
        setStatus("CHARGING");
        setBattery(getBattery() + 30);
        setStatus("AVAILABLE");
    
}
    
    
    
    
    
    
}
