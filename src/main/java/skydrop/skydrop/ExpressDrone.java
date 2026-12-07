/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */

public class ExpressDrone extends Drone {

    public ExpressDrone(String i, String m, int b) {
        super(i, m, b, 4);
    }

    public double calculateFee(Parcel p) {
        return 80 + 20 * p.getWeight() + 40;
    }

    public int batteryCost() {
        return 20;
    }

    public void charge() {
        setStatus("CHARGING");
        setBattery(getBattery() + 40);
        setStatus("AVAILABLE");
    
}   
    
    
    
    
    
    
    
}
